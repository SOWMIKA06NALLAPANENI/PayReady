
package com.payready1.empmanagement.reconciliation;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.PayGroupSummary;
import com.payready1.empmanagement.repository.EmployeeRepository;

@Service
public class PayrollReconciliationService {

    private final EmployeeRepository employeeRepository;

    public PayrollReconciliationService(
            EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<PayrollReconciliationReport> reconcilePayroll(
            String filePath) throws IOException {

        Map<String, PayrollReconciliationReport> sourceData =
                new HashMap<>();

        List<String> lines = Files.readAllLines(Path.of(filePath));

        // Read source payroll CSV
        for (int i = 0; i < lines.size(); i++) {

            String line = lines.get(i).trim();

            if (line.isEmpty()) {
                continue;
            }

            if (line.toLowerCase().startsWith("pay_group,")) {
                continue;
            }

            String[] data = line.split(",", -1);

            if (data.length != 3) {
                throw new IllegalArgumentException(
                    "Invalid CSV format at line " + (i + 1)
                );
            }

            String payGroup = data[0].trim().toUpperCase();

            PayrollReconciliationReport report =
                    new PayrollReconciliationReport();

            report.setPayGroup(payGroup);
            report.setSourceEmployeeCount(
                    Integer.parseInt(data[1].trim())
            );
            report.setSourceTotalSalary(
                    new BigDecimal(data[2].trim())
            );

            sourceData.put(payGroup, report);
        }

        // Fetch actual database totals
        List<PayGroupSummary> databaseData =
                employeeRepository.getReadyPayrollSummary();

        // Compare source and database values
        for (PayGroupSummary database : databaseData) {

            String payGroup = database.getPayGroup();

            PayrollReconciliationReport report =
                    sourceData.get(payGroup);

            if (report == null) {
                continue;
            }

            report.setDatabaseEmployeeCount(
                    database.getEmployeeCount()
            );

            report.setDatabaseTotalSalary(
                    database.getTotalSalary()
            );

            BigDecimal difference =
                    report.getSourceTotalSalary()
                          .subtract(database.getTotalSalary())
                          .abs();

            report.setSalaryDifference(difference);

            boolean countMatches =
                    report.getSourceEmployeeCount()
                    == database.getEmployeeCount();

            boolean salaryMatches =
                    difference.compareTo(BigDecimal.ZERO) == 0;

            if (countMatches && salaryMatches) {
                report.setStatus("MATCH");
            } else {
                report.setStatus("MISMATCH");
            }
        }

        return List.copyOf(sourceData.values());
    }
}
