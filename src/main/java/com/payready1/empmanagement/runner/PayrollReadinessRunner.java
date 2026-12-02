
package com.payready1.empmanagement.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.service.EmployeeService;
import com.payready1.empmanagement.validation.EmployeeValidationService;


public class PayrollReadinessRunner implements CommandLineRunner {

    private final EmployeeService employeeService;
    private final EmployeeValidationService validationService;

    public PayrollReadinessRunner(
            EmployeeService employeeService,
            EmployeeValidationService validationService) {

        this.employeeService = employeeService;
        this.validationService = validationService;
    }

    @Override
    public void run(String... args) {

        List<Employee> employees = employeeService.getAllEmployees();

        int readyCount = 0;
        int notReadyCount = 0;

        System.out.println("\n==========================================");
        System.out.println("       PAYROLL READINESS REPORT");
        System.out.println("==========================================");

        for (Employee employee : employees) {

            List<String> errors =
                    validationService.validateEmployee(employee);

            System.out.println("\nEmployee ID: " + employee.getId());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("Pay Group: " + employee.getPayGroup());

            if (errors.isEmpty()) {

                System.out.println("Status: READY");
                readyCount++;

            } else {

                System.out.println("Status: NOT READY");
                System.out.println("Validation Issues:");

                for (String error : errors) {
                    System.out.println(" - " + error);
                }

                notReadyCount++;
            }
        }

        System.out.println("\n==========================================");
        System.out.println("       READINESS SUMMARY");
        System.out.println("==========================================");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Ready: " + readyCount);
        System.out.println("Not Ready: " + notReadyCount);
        System.out.println("==========================================");
    }
}
