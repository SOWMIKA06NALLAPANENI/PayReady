
package com.payready1.empmanagement.migration;

import java.util.ArrayList;
import java.util.List;

public class MigrationReport {

    private int importedCount;
    private int rejectedCount;

    private List<String> rejectedRecords = new ArrayList<>();

    public int getImportedCount() {
        return importedCount;
    }

    public void setImportedCount(int importedCount) {
        this.importedCount = importedCount;
    }

    public int getRejectedCount() {
        return rejectedCount;
    }

    public void setRejectedCount(int rejectedCount) {
        this.rejectedCount = rejectedCount;
    }

    public List<String> getRejectedRecords() {
        return rejectedRecords;
    }

    public void addRejectedRecord(String reason) {
        rejectedRecords.add(reason);
        rejectedCount++;
    }
}
