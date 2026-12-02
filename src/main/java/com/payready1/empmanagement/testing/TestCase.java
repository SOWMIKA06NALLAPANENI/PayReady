
package com.payready1.empmanagement.testing;

public class TestCase {

    private String testCaseId;
    private String scenario;
    private String expectedResult;
    private String actualResult;
    private String status;

    public TestCase(String testCaseId, String scenario,
                    String expectedResult, String actualResult,
                    String status) {

        this.testCaseId = testCaseId;
        this.scenario = scenario;
        this.expectedResult = expectedResult;
        this.actualResult = actualResult;
        this.status = status;
    }

    public String getTestCaseId() {
        return testCaseId;
    }

    public String getScenario() {
        return scenario;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public String getActualResult() {
        return actualResult;
    }

    public String getStatus() {
        return status;
    }
}
