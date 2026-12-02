
package com.payready1.empmanagement;

import java.math.BigDecimal;

public class PayGroupSummary {

    private String payGroup;
    private int employeeCount;
    private BigDecimal totalSalary;

    public PayGroupSummary(String payGroup, int employeeCount,
                           BigDecimal totalSalary) {
        this.payGroup = payGroup;
        this.employeeCount = employeeCount;
        this.totalSalary = totalSalary;
    }

    public String getPayGroup() {
        return payGroup;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public BigDecimal getTotalSalary() {
        return totalSalary;
    }
}
