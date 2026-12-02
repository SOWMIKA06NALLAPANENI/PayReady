
package com.payready1.empmanagement.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.repository.EmployeeRepository;
import com.payready1.empmanagement.validation.EmployeeValidationService;

@Service
public class PayrollService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeValidationService validationService;

    public PayrollService(
            EmployeeRepository employeeRepository,
            EmployeeValidationService validationService) {

        this.employeeRepository = employeeRepository;
        this.validationService = validationService;
    }

    public List<Employee> getPayrollReadyEmployees() {

        List<Employee> allEmployees =
                employeeRepository.findAllEmployees();

        List<Employee> readyEmployees = new ArrayList<>();

        for (Employee employee : allEmployees) {

            List<String> errors =
                    validationService.validateEmployee(employee);

            if (errors.isEmpty()) {
                readyEmployees.add(employee);
            }
        }

        return readyEmployees;
    }
}

