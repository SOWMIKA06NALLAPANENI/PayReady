
package com.payready1.empmanagement.runner;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.PayGroupSummary;
import com.payready1.empmanagement.service.EmployeeService;
import com.payready1.empmanagement.validation.EmployeeValidationService;
import com.payready1.empmanagement.service.PayrollService;

@Component
@Order(4)
public class MainMenuRunner implements CommandLineRunner {

    private final EmployeeService employeeService;
    private final EmployeeValidationService validationService;
    private final PayrollService payrollService;

    public MainMenuRunner(
            EmployeeService employeeService,
            EmployeeValidationService validationService,
            PayrollService payrollService) {

        this.employeeService = employeeService;
        this.validationService = validationService;
        this.payrollService = payrollService;
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("       PAYREADY MAIN MENU");
            System.out.println("==================================");

            System.out.println("1. City-wise Employee Search");
            System.out.println("2. Payroll Readiness Report");
            System.out.println("3. Pay Group-wise Summary");
            System.out.println("4. Add Employee");
            System.out.println("5. Search Employee by ID");
            System.out.println("6. Update Employee");
            System.out.println("7. Delete Employee");
            System.out.println("8. Exit");

            System.out.println("==================================");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                choice = 0;
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    searchEmployeesByCity(scanner);
                    break;

                case 2:
                    showPayrollReadiness();
                    break;

                case 3:
                    showPayGroupSummary();
                    break;

                case 4:
                    addEmployee(scanner);
                    break;

                case 5:
                    searchEmployeeById(scanner);
                    break;

                case 6:
                    updateEmployee(scanner);
                    break;

                case 7:
                    deleteEmployee(scanner);
                    break;

                case 8:
                    System.out.println("Thank you for using PayReady!");
                    break;

                default:
                    System.out.println("Invalid choice. Select 1 to 8.");
            }

        } while (choice != 8);
    }

    // FEATURE 1: CITY-WISE EMPLOYEE SEARCH

    private void searchEmployeesByCity(Scanner scanner) {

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

            for (Employee employee : employees) {
                System.out.println("----------------------------------");
                System.out.println("ID: " + employee.getId());
                System.out.println("Name: " + employee.getName());
                System.out.println("Salary: " + employee.getSalary());
                System.out.println("DOJ: " + employee.getDoj());
                System.out.println("Address: " + employee.getAddress());
                System.out.println("Pay Group: " + employee.getPayGroup());
            }

            System.out.println("\nTotal Employees: " + employees.size());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // FEATURE 2: PAYROLL READINESS REPORT

    private void showPayrollReadiness() {

        List<Employee> employees = employeeService.getAllEmployees();

        int readyCount = 0;
        int notReadyCount = 0;

        System.out.println("\n==================================");
        System.out.println("     PAYROLL READINESS REPORT");
        System.out.println("==================================");

        for (Employee employee : employees) {

            List<String> errors =
                    validationService.validateEmployee(employee);

            System.out.println("\nEmployee ID: " + employee.getId());
            System.out.println("Name: " + employee.getName());

            if (errors.isEmpty()) {
                System.out.println("Status: READY");
                readyCount++;

            } else {
                System.out.println("Status: NOT READY");
                notReadyCount++;

                for (String error : errors) {
                    System.out.println(" - " + error);
                }
            }
        }

        System.out.println("\nTotal Employees: " + employees.size());
        System.out.println("Ready: " + readyCount);
        System.out.println("Not Ready: " + notReadyCount);
    }

    // FEATURE 3: PAY GROUP-WISE SUMMARY

    private void showPayGroupSummary() {

        List<PayGroupSummary> summaries =
                employeeService.getReadyPayrollSummary();

        System.out.println("\n======================================");
        System.out.println("   PAYROLL-READY PAY GROUP SUMMARY");
        System.out.println("======================================");

        System.out.printf("%-15s %-18s %-15s%n",
                "PAY GROUP", "READY EMPLOYEES", "TOTAL SALARY");

        System.out.println("--------------------------------------");

        for (PayGroupSummary summary : summaries) {

            System.out.printf("%-15s %-18d ₹%-15s%n",
                    summary.getPayGroup(),
                    summary.getEmployeeCount(),
                    summary.getTotalSalary());
        }

        System.out.println("======================================");
    }

    private void testPayrollFiltering() {

        List<Employee> readyEmployees =
                payrollService.getPayrollReadyEmployees();

        System.out.println("\n===== PAYROLL-READY EMPLOYEES =====");

        for (Employee employee : readyEmployees) {
            System.out.println(
                employee.getId() + " - " +
                employee.getName() + " - " +
                employee.getSalary()
            );
        }

        System.out.println(
            "Total Payroll-Ready Employees: " +
            readyEmployees.size()
        );
    }

    // FEATURE 4: ADD EMPLOYEE

    private void addEmployee(Scanner scanner) {

        try {
            Employee employee = new Employee();

            System.out.print("Enter Employee ID: ");
            employee.setId(Integer.parseInt(scanner.nextLine()));

            System.out.print("Enter Name: ");
            employee.setName(scanner.nextLine());

            System.out.print("Enter Salary: ");
            employee.setSalary(
                new java.math.BigDecimal(scanner.nextLine())
            );

            System.out.print("Enter DOJ (YYYY-MM-DD): ");
            employee.setDoj(
                java.time.LocalDate.parse(scanner.nextLine())
            );

            System.out.print("Enter Address: ");
            employee.setAddress(scanner.nextLine());

            System.out.print("Enter Pay Group (MONTHLY/WEEKLY): ");
            employee.setPayGroup(scanner.nextLine());

            String result = employeeService.addEmployee(employee);

            System.out.println(result);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    // FEATURE 5: SEARCH EMPLOYEE BY ID

    private void searchEmployeeById(Scanner scanner) {

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            Employee employee = employeeService.getEmployeeById(id);

            System.out.println("\n===== EMPLOYEE DETAILS =====");
            System.out.println("ID: " + employee.getId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Salary: " + employee.getSalary());
            System.out.println("DOJ: " + employee.getDoj());
            System.out.println("Address: " + employee.getAddress());
            System.out.println("Pay Group: " + employee.getPayGroup());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // FEATURE 6: UPDATE EMPLOYEE

    private void updateEmployee(Scanner scanner) {

        try {
            System.out.print("Enter Employee ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());

            Employee employee = employeeService.getEmployeeById(id);

            System.out.println("Existing Employee: " + employee.getName());

            System.out.print("Enter New Name: ");
            employee.setName(scanner.nextLine());

            System.out.print("Enter New Salary: ");
            employee.setSalary(
                new java.math.BigDecimal(scanner.nextLine())
            );

            System.out.print("Enter New DOJ (YYYY-MM-DD): ");
            employee.setDoj(
                java.time.LocalDate.parse(scanner.nextLine())
            );

            System.out.print("Enter New Address: ");
            employee.setAddress(scanner.nextLine());

            System.out.print("Enter New Pay Group: ");
            employee.setPayGroup(scanner.nextLine());

            String result = employeeService.updateEmployee(employee);

            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // FEATURE 7: DELETE EMPLOYEE

    private void deleteEmployee(Scanner scanner) {

        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            String result = employeeService.deleteEmployee(id);

            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
