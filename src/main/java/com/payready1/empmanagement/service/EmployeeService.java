
package com.payready1.empmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.repository.EmployeeRepository;
import com.payready1.empmanagement.PayGroupSummary;
import com.payready1.empmanagement.validation.EmployeeValidationService;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeValidationService validationService;

    // Constructor Injection
    public EmployeeService(EmployeeRepository employeeRepository,
    		EmployeeValidationService validationService ) {
        this.employeeRepository = employeeRepository;
        this.validationService = validationService;
    }

    // Get employees based on city
    public List<Employee> getEmployeesByCity(String city) {

        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "City name cannot be empty"
            );
        }

        return employeeRepository.findByCity(city);
    }

public List<Employee> getAllEmployees() {
    return employeeRepository.findAllEmployees();
}


public List<PayGroupSummary> getPayGroupSummary() {
    return employeeRepository.getPayGroupSummary();
}


public List<PayGroupSummary> getReadyPayrollSummary() {
    return employeeRepository.getReadyPayrollSummary();
}


public String addEmployee(Employee employee) {

    List<String> errors =
            validationService.validateEmployee(employee);

    if (!errors.isEmpty()) {
        throw new IllegalArgumentException(
            String.join(", ", errors)
        );
    }

    if (employeeRepository.findEmployeeById(employee.getId()) != null) {
        throw new IllegalArgumentException(
            "Employee ID already exists"
        );
    }

    int result = employeeRepository.addEmployee(employee);

    return result == 1
            ? "Employee added successfully"
            : "Employee could not be added";
}

public String updateEmployee(Employee employee) {

    Employee existing =
            employeeRepository.findEmployeeById(employee.getId());

    if (existing == null) {
        throw new IllegalArgumentException(
            "Employee not found"
        );
    }

    List<String> errors =
            validationService.validateEmployee(employee);

    if (!errors.isEmpty()) {
        throw new IllegalArgumentException(
            String.join(", ", errors)
        );
    }

    int result = employeeRepository.updateEmployee(employee);

    return result == 1
            ? "Employee updated successfully"
            : "Employee update failed";
}

public String deleteEmployee(int id) {

    Employee existing =
            employeeRepository.findEmployeeById(id);

    if (existing == null) {
        throw new IllegalArgumentException(
            "Employee not found"
        );
    }

    int result = employeeRepository.deleteEmployee(id);

    return result == 1
            ? "Employee deleted successfully"
            : "Employee deletion failed";
}

public Employee getEmployeeById(int id) {

    Employee employee =
            employeeRepository.findEmployeeById(id);

    if (employee == null) {
        throw new IllegalArgumentException(
            "Employee not found with ID: " + id
        );
    }

    return employee;
}

}
