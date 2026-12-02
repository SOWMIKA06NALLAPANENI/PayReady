
package com.payready1.empmanagement.reconciliation;

import java.math.BigDecimal;

public class PayrollReconciliationReport {

    private String payGroup;

    private int sourceEmployeeCount;
    private int databaseEmployeeCount;

    private BigDecimal sourceTotalSalary;
    private BigDecimal databaseTotalSalary;

    private BigDecimal salaryDifference;

    private String status;

    public String getPayGroup() {
        return payGroup;
    }

    public void setPayGroup(String payGroup) {
        this.payGroup = payGroup;
    }

    public int getSourceEmployeeCount() {
        return sourceEmployeeCount;
    }

    public void setSourceEmployeeCount(int sourceEmployeeCount) {
        this.sourceEmployeeCount = sourceEmployeeCount;
    }

    public int getDatabaseEmployeeCount() {
        return databaseEmployeeCount;
    }

    public void setDatabaseEmployeeCount(int databaseEmployeeCount) {
        this.databaseEmployeeCount = databaseEmployeeCount;
    }

    public BigDecimal getSourceTotalSalary() {
        return sourceTotalSalary;
    }

    public void setSourceTotalSalary(BigDecimal sourceTotalSalary) {
        this.sourceTotalSalary = sourceTotalSalary;
    }

    public BigDecimal getDatabaseTotalSalary() {
        return databaseTotalSalary;
    }

    public void setDatabaseTotalSalary(BigDecimal databaseTotalSalary) {
        this.databaseTotalSalary = databaseTotalSalary;
    }

    public BigDecimal getSalaryDifference() {
        return salaryDifference;
    }

    public void setSalaryDifference(BigDecimal salaryDifference) {
        this.salaryDifference = salaryDifference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

