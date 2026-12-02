
package com.payready1.empmanagement.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.payready1.empmanagement.testing.ImplementationTestingService;
import com.payready1.empmanagement.testing.TestCase;

@Component
@Order(3)
public class ImplementationTestingRunner implements CommandLineRunner {

    private final ImplementationTestingService testingService;

    public ImplementationTestingRunner(
            ImplementationTestingService testingService) {
        this.testingService = testingService;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n");
        System.out.println("==========================================================");
        System.out.println("          IMPLEMENTATION TESTING REPORT");
        System.out.println("==========================================================");

        List<TestCase> results = testingService.executeTests();

        int passed = 0;
        int failed = 0;

        System.out.printf(
            "%-10s %-30s %-12s%n",
            "TEST ID", "SCENARIO", "STATUS"
        );

        System.out.println(
            "----------------------------------------------------------"
        );

        for (TestCase test : results) {

            System.out.printf(
                "%-10s %-30s %-12s%n",
                test.getTestCaseId(),
                test.getScenario(),
                test.getStatus()
            );

            System.out.println(
                "Expected: " + test.getExpectedResult()
            );

            System.out.println(
                "Actual  : " + test.getActualResult()
            );

            System.out.println();

            if ("PASS".equals(test.getStatus())) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("==========================================================");
        System.out.println("TOTAL TEST CASES : " + results.size());
        System.out.println("PASSED           : " + passed);
        System.out.println("FAILED           : " + failed);
        System.out.println("==========================================================");

        if (failed == 0) {
            System.out.println("OVERALL RESULT: ALL TESTS PASSED");
        } else {
            System.out.println("OVERALL RESULT: SOME TESTS FAILED");
        }

        System.out.println("==========================================================");
    }
}
