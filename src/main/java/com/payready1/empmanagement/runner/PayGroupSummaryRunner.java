
package com.payready1.empmanagement.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.PayGroupSummary;
import com.payready1.empmanagement.service.EmployeeService;

@Component
public class PayGroupSummaryRunner implements CommandLineRunner {

    private final EmployeeService employeeService;

    public PayGroupSummaryRunner(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

   
    public void run(String... args) {

        List<PayGroupSummary> summaries =
                employeeService.getPayGroupSummary();

        System.out.println("\n======================================");
        System.out.println("       PAY GROUP-WISE SUMMARY");
        System.out.println("======================================");

        System.out.printf("%-15s %-18s %-15s%n",
                "PAY GROUP", "EMPLOYEE COUNT", "TOTAL SALARY");

        System.out.println("--------------------------------------");

        for (PayGroupSummary summary : summaries) {

            System.out.printf("%-15s %-18d ₹%-15s%n",
                    summary.getPayGroup(),
                    summary.getEmployeeCount(),
                    summary.getTotalSalary());
        }

        System.out.println("======================================");
    }
}
