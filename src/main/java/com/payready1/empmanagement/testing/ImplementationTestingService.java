
package com.payready1.empmanagement.testing;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.validation.EmployeeValidationService;

@Service
public class ImplementationTestingService {

    private final EmployeeValidationService validationService;

    public ImplementationTestingService(
            EmployeeValidationService validationService) {
        this.validationService = validationService;
    }

    public List<TestCase> executeTests() {

        List<TestCase> results = new ArrayList<>();

        // TC001: Valid employee details
        Employee employee1 = createEmployee();
        results.add(runTest(
            "TC001",
            "Valid employee details",
            employee1,
            true
        ));

        // TC002: Zero salary
        Employee employee2 = createEmployee();
        employee2.setSalary(BigDecimal.ZERO);

        results.add(runTest(
            "TC002",
            "Employee with zero salary",
            employee2,
            false
        ));

        // TC003: Missing employee name
        Employee employee3 = createEmployee();
        employee3.setName("");

        results.add(runTest(
            "TC003",
            "Employee name is missing",
            employee3,
            false
        ));

        // TC004: Future joining date
        Employee employee4 = createEmployee();
        employee4.setDoj(LocalDate.now().plusDays(10));

        results.add(runTest(
            "TC004",
            "Future date of joining",
            employee4,
            false
        ));

        // TC005: Invalid pay group
        Employee employee5 = createEmployee();
        employee5.setPayGroup("YEARLY");

        results.add(runTest(
            "TC005",
            "Invalid pay group",
            employee5,
            false
        ));

        return results;
    }

    private TestCase runTest(
            String id,
            String scenario,
            Employee employee,
            boolean shouldBeValid) {

        List<String> errors =
            validationService.validateEmployee(employee);

        boolean actualValid = errors.isEmpty();

        String expected = shouldBeValid
                ? "Validation should pass"
                : "Validation should fail";

        String actual = actualValid
                ? "Validation passed"
                : "Validation failed: " + String.join(", ", errors);

        String status = actualValid == shouldBeValid
                ? "PASS"
                : "FAIL";

        return new TestCase(
            id, scenario, expected, actual, status
        );
    }

    private Employee createEmployee() {

        Employee employee = new Employee();

        employee.setId(900);
        employee.setName("Test Employee");
        employee.setSalary(new BigDecimal("35000"));
        employee.setDoj(LocalDate.now().minusDays(30));
        employee.setAddress("Hyderabad");
        employee.setPayGroup("MONTHLY");

        return employee;
    }
}
