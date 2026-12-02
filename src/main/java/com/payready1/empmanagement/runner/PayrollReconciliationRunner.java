
package com.payready1.empmanagement.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.reconciliation.PayrollReconciliationReport;
import com.payready1.empmanagement.reconciliation.PayrollReconciliationService;

@Component
@Order(2)
public class PayrollReconciliationRunner implements CommandLineRunner {

    private final PayrollReconciliationService reconciliationService;

    public PayrollReconciliationRunner(
            PayrollReconciliationService reconciliationService) {
        this.reconciliationService = reconciliationService;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("          PAYROLL RECONCILIATION REPORT");
        System.out.println("==================================================");

        List<PayrollReconciliationReport> reports =
                reconciliationService.reconcilePayroll(
                    "reconciliation-files/source_payroll.csv"
                );

        System.out.printf(
            "%-12s %-12s %-12s %-15s %-15s %-12s%n",
            "PAY GROUP",
            "SOURCE COUNT",
            "DB COUNT",
            "SOURCE TOTAL",
            "DB TOTAL",
            "STATUS"
        );

        System.out.println(
            "--------------------------------------------------------------------------"
        );

        for (PayrollReconciliationReport report : reports) {

            System.out.printf(
                "%-12s %-12d %-12d %-15s %-15s %-12s%n",
                report.getPayGroup(),
                report.getSourceEmployeeCount(),
                report.getDatabaseEmployeeCount(),
                report.getSourceTotalSalary(),
                report.getDatabaseTotalSalary(),
                report.getStatus()
            );

            System.out.println(
                "Salary Difference: ₹" + report.getSalaryDifference()
            );

            System.out.println();
        }

        System.out.println("==================================================");
        System.out.println("       RECONCILIATION COMPLETED");
        System.out.println("==================================================");
    }
}
