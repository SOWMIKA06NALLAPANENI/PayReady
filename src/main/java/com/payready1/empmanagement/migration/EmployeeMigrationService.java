
package com.payready1.empmanagement.migration;
import java.time.format.DateTimeFormatter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.repository.EmployeeRepository;
import com.payready1.empmanagement.validation.EmployeeValidationService;

@Service
public class EmployeeMigrationService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeValidationService validationService;

    // Constructor Injection
    public EmployeeMigrationService(
            EmployeeRepository employeeRepository,
            EmployeeValidationService validationService) {

        this.employeeRepository = employeeRepository;
        this.validationService = validationService;
    }

    public MigrationReport migrateEmployees(String filePath)
            throws IOException {

        MigrationReport report = new MigrationReport();

        List<String> lines = Files.readAllLines(Path.of(filePath));

        for (int i = 0; i < lines.size(); i++) {

            String line = lines.get(i).trim();

            // Skip blank lines
            if (line.isEmpty()) {
                continue;
            }

            // Skip the CSV header
            if (line.toLowerCase().startsWith("id,")) {
                continue;
            }

            try {

                String[] data = line.split(",", -1);

                // Check whether all 6 columns are present
                if (data.length != 6) {
                    throw new IllegalArgumentException(
                        "Expected 6 columns, but found " + data.length
                    );
                }

                // Convert CSV values into Employee object
                Employee employee = new Employee();

                employee.setId(Integer.parseInt(data[0].trim()));
                employee.setName(data[1].trim());
                employee.setSalary(
                    new BigDecimal(data[2].trim())
                );
                DateTimeFormatter formatter =
                	    DateTimeFormatter.ofPattern("yyyy-MM-dd");

                	employee.setDoj(
                	    LocalDate.parse(data[3].trim(), formatter)
                	);
                employee.setAddress(data[4].trim());
                employee.setPayGroup(data[5].trim());

                // Check for duplicate employee ID
                if (employeeRepository.findEmployeeById(
                        employee.getId()) != null) {

                    report.addRejectedRecord(
                        "Line " + (i + 1) +
                        ": Employee ID " + employee.getId() +
                        " already exists"
                    );

                    continue;
                }

                // Validate employee details
                List<String> errors =
                    validationService.validateEmployee(employee);

                if (!errors.isEmpty()) {

                    report.addRejectedRecord(
                        "Line " + (i + 1) + ": " +
                        String.join(", ", errors)
                    );

                    continue;
                }

                // Insert valid employee into database
                employeeRepository.addEmployee(employee);

                report.setImportedCount(
                    report.getImportedCount() + 1
                );

            } catch (Exception e) {

                report.addRejectedRecord(
                    "Line " + (i + 1) + ": " + e.getMessage()
                );
            }
        }

        return report;
    }
}
