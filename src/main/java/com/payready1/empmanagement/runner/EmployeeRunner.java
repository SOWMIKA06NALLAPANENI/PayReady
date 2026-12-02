
package com.payready1.empmanagement.runner;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.service.EmployeeService;


public class EmployeeRunner implements CommandLineRunner {

    private final EmployeeService employeeService;

    public EmployeeRunner(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       PAYREADY EMPLOYEE SYSTEM   ");
        System.out.println("==================================");

        System.out.print("Enter city name: ");
        String city = scanner.nextLine();

        try {

            List<Employee> employees =
                    employeeService.getEmployeesByCity(city);

            if (employees.isEmpty()) {
                System.out.println("No employees found in " + city);
                return;
            }

            System.out.println("\nEMPLOYEE DETAILS - " + city.toUpperCase());

            System.out.printf(
                "%-8s %-15s %-12s %-15s %-20s %-12s%n",
                "ID", "NAME", "SALARY", "DOJ", "ADDRESS", "PAY GROUP"
            );

            System.out.println(
                "--------------------------------------------------------------------------"
            );

            for (Employee employee : employees) {

                System.out.printf(
                    "%-8d %-15s %-12s %-15s %-20s %-12s%n",
                    employee.getId(),
                    employee.getName(),
                    employee.getSalary(),
                    employee.getDoj(),
                    employee.getAddress(),
                    employee.getPayGroup()
                );
            }

            System.out.println(
                "\nTotal Employees Found: " + employees.size()
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
