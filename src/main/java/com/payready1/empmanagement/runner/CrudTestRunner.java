
package com.payready1.empmanagement.runner;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.repository.EmployeeRepository;


public class CrudTestRunner implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    public CrudTestRunner(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== CRUD TESTING =====");

        // TEST 1: READ
        System.out.println("\n1. TEST READ");

        Employee existing =
                employeeRepository.findEmployeeById(101);

        if (existing != null) {
            System.out.println("Found: " + existing.getName());
        } else {
            System.out.println("Employee not found");
        }

        // TEST 2: CREATE
        System.out.println("\n2. TEST CREATE");

        Employee newEmployee = new Employee();

        newEmployee.setId(111);
        newEmployee.setName("Test Employee");
        newEmployee.setSalary(new BigDecimal("30000"));
        newEmployee.setDoj(LocalDate.of(2025, 1, 15));
        newEmployee.setAddress("Madhapur, Hyderabad");
        newEmployee.setPayGroup("MONTHLY");

        try {
            int inserted =
                    employeeRepository.addEmployee(newEmployee);

            System.out.println("Inserted rows: " + inserted);

        } catch (org.springframework.dao.DuplicateKeyException e) {
            System.out.println("Employee ID 111 already exists.");
        }

        // TEST 3: UPDATE
        System.out.println("\n3. TEST UPDATE");

        Employee employee =
                employeeRepository.findEmployeeById(111);

        if (employee != null) {

            employee.setSalary(new BigDecimal("35000"));
            employee.setAddress("Gachibowli, Hyderabad");

            int updated =
                    employeeRepository.updateEmployee(employee);

            System.out.println("Updated rows: " + updated);
        }

        // TEST 4: DELETE
        System.out.println("\n4. TEST DELETE");

        int deleted =
                employeeRepository.deleteEmployee(111);

        System.out.println("Deleted rows: " + deleted);

        // VERIFY DELETE
        Employee deletedEmployee =
                employeeRepository.findEmployeeById(111);

        System.out.println(
            deletedEmployee == null
                ? "Delete verification successful"
                : "Employee still exists"
        );

        System.out.println("\n===== CRUD TEST COMPLETED =====");
    }
}
