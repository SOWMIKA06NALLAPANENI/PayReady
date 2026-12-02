
package com.payready1.empmanagement.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.payready1.empmanagement.Employee;
import com.payready1.empmanagement.PayGroupSummary;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    // Constructor Injection
    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper: Converts database rows into Employee objects
    private final RowMapper<Employee> employeeRowMapper =
            new RowMapper<Employee>() {

        @Override
        public Employee mapRow(ResultSet rs, int rowNum)
                throws SQLException {

            Employee employee = new Employee();

            employee.setId(rs.getInt("id"));
            employee.setName(rs.getString("name"));
            employee.setSalary(rs.getBigDecimal("salary"));

            if (rs.getDate("doj") != null) {
                employee.setDoj(
                    rs.getDate("doj").toLocalDate()
                );
            }

            employee.setAddress(rs.getString("address"));
            employee.setPayGroup(rs.getString("pay_group"));

            return employee;
        }
    };

    // Search employees based on city
    public List<Employee> findByCity(String city) {

        String sql = """
                SELECT id, name, salary, doj, address, pay_group
                FROM employee
                WHERE LOWER(address) LIKE LOWER(?)
                """;

        return jdbcTemplate.query(
                sql,
                employeeRowMapper,
                "%" + city.trim() + "%"
        );
    }
    

public List<Employee> findAllEmployees() {

    String sql = """
        SELECT id, name, salary, doj, address, pay_group
        FROM employee
        """;

    return jdbcTemplate.query(sql, employeeRowMapper);
}


public List<PayGroupSummary> getPayGroupSummary() {

    String sql = """
        SELECT pay_group,
               COUNT(*) AS employee_count,
               SUM(salary) AS total_salary
        FROM employee
        WHERE pay_group IS NOT NULL
        GROUP BY pay_group
        ORDER BY pay_group
        """;

    return jdbcTemplate.query(sql, (rs, rowNum) ->
        new PayGroupSummary(
            rs.getString("pay_group"),
            rs.getInt("employee_count"),
            rs.getBigDecimal("total_salary")
        )
    );
}


public List<PayGroupSummary> getReadyPayrollSummary() {

    String sql = """
        SELECT e.pay_group,
               COUNT(*) AS employee_count,
               SUM(e.salary) AS total_salary
        FROM employee e
        WHERE e.pay_group IN ('MONTHLY', 'WEEKLY')
          AND e.name IS NOT NULL
          AND TRIM(e.name) <> ''
          AND e.salary IS NOT NULL
          AND e.salary > 0
          AND e.doj IS NOT NULL
          AND e.doj <= CURRENT_DATE
          AND e.address IS NOT NULL
          AND TRIM(e.address) <> ''
        GROUP BY e.pay_group
        ORDER BY e.pay_group
        """;

    return jdbcTemplate.query(sql, (rs, rowNum) ->
        new PayGroupSummary(
            rs.getString("pay_group"),
            rs.getInt("employee_count"),
            rs.getBigDecimal("total_salary")
        )
    );
}


public Employee findEmployeeById(int id) {

    String sql = """
        SELECT id, name, salary, doj, address, pay_group
        FROM employee
        WHERE id = ?
        """;

    List<Employee> employees = jdbcTemplate.query(
        sql,
        employeeRowMapper,
        id
    );

    return employees.isEmpty() ? null : employees.get(0);
}


public int addEmployee(Employee employee) {

    String sql = """
        INSERT INTO employee
        (id, name, salary, doj, address, pay_group)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    return jdbcTemplate.update(
        sql,
        employee.getId(),
        employee.getName(),
        employee.getSalary(),
        java.sql.Date.valueOf(employee.getDoj()),
        employee.getAddress(),
        employee.getPayGroup()
    );
}



public int updateEmployee(Employee employee) {

    String sql = """
        UPDATE employee
        SET name = ?,
            salary = ?,
            doj = ?,
            address = ?,
            pay_group = ?
        WHERE id = ?
        """;

    return jdbcTemplate.update(
        sql,
        employee.getName(),
        employee.getSalary(),
        java.sql.Date.valueOf(employee.getDoj()),
        employee.getAddress(),
        employee.getPayGroup(),
        employee.getId()
    );
}


public int deleteEmployee(int id) {

    String sql = """
        DELETE FROM employee
        WHERE id = ?
        """;

    return jdbcTemplate.update(sql, id);
}

    
}
