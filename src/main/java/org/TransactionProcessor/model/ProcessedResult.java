package org.TransactionProcessor.model;

public class ProcessedResult {
    private int successCount;
    private int failedCount;

    public ProcessedResult(int successCount, int failedCount) {
        this.successCount = successCount;
        this.failedCount = failedCount;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    @Override
    public String toString() {
        return "ProcessedResult{" +
                "successCount=" + successCount +
                ", failedCount=" + failedCount +
                '}';
    }
}
