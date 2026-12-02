
package com.payready1.empmanagement.validation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.Employee;

@Service
public class EmployeeValidationService {

    public List<String> validateEmployee(Employee employee) {

        List<String> errors = new ArrayList<>();

        // 1. Validate employee name
        if (employee.getName() == null ||
            employee.getName().trim().isEmpty()) {
            errors.add("Employee name is missing");
        }

        // 2. Validate salary
        if (employee.getSalary() == null ||
            employee.getSalary().signum() <= 0) {
            errors.add("Salary must be greater than zero");
        }

        // 3. Validate date of joining
        if (employee.getDoj() == null) {
            errors.add("Date of joining is missing");
        } else if (employee.getDoj().isAfter(LocalDate.now())) {
            errors.add("Date of joining cannot be in the future");
        }

        // 4. Validate address
        if (employee.getAddress() == null ||
            employee.getAddress().trim().isEmpty()) {
            errors.add("Employee address is missing");
        }

        // 5. Validate pay group
        if (employee.getPayGroup() == null ||
            !(employee.getPayGroup().equalsIgnoreCase("MONTHLY") ||
              employee.getPayGroup().equalsIgnoreCase("WEEKLY"))) {
            errors.add("Invalid pay group. Allowed: MONTHLY or WEEKLY");
        }

        return errors;
    }
}
