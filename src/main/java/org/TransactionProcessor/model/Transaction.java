package org.TransactionProcessor.model;

import java.time.Instant;

public class Transaction {

    private String id;
    private String acquirerId;
    private double amount;
    private Instant timestamp;
    private TransactionStatus status;

    public Transaction(String id, String acquirerId, double amount, Instant timestamp, TransactionStatus status) {
        this.id = id;
        this.acquirerId = acquirerId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
    }

    public String getTransactionId() {
        return id;
    }

    public String getAcquirerId() {
        return acquirerId;
    }

    public double getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", acquirerId='" + acquirerId + '\'' +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                ", status=" + status +
                '}';
    }
}



