
package com.payready1.empmanagement.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.migration.EmployeeMigrationService;
import com.payready1.empmanagement.migration.MigrationReport;

@Component
@Order(1)
public class MigrationRunner implements CommandLineRunner {

    private final EmployeeMigrationService migrationService;

    // Constructor Injection
    public MigrationRunner(EmployeeMigrationService migrationService) {
        this.migrationService = migrationService;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("\n");
        System.out.println("==========================================");
        System.out.println("       EMPLOYEE DATA MIGRATION");
        System.out.println("==========================================");

        try {

            MigrationReport report = migrationService.migrateEmployees(
                "migration-files/employees_migration.csv"
            );

            System.out.println("\nMigration Completed!");

            System.out.println("------------------------------------------");
            System.out.println("Imported Employees : " + report.getImportedCount());
            System.out.println("Rejected Employees : " + report.getRejectedCount());
            System.out.println("------------------------------------------");

            if (!report.getRejectedRecords().isEmpty()) {

                System.out.println("\nREJECTION DETAILS:");

                for (String reason : report.getRejectedRecords()) {
                    System.out.println("- " + reason);
                }

            } else {
                System.out.println("No rejected records.");
            }

        } catch (Exception e) {

            System.out.println("\nMigration Failed!");
            System.out.println("Reason: " + e.getMessage());

        }

        System.out.println("==========================================");
        System.out.println("       MIGRATION REPORT COMPLETED");
        System.out.println("==========================================\n");
    }
}
