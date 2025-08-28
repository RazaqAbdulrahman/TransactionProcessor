package org.TransactionProcessor.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Batch {

    private final String batchId;
    private final List<Transaction> transactions;
    private double totalAmount = 0.0; // running total in naira

    public Batch(String batchId) {
        this.batchId = batchId;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        totalAmount += transaction.getAmount();
    }

    public String getBatchId() {
        return batchId;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public int size() {
        return transactions.size();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return "Batch{" +
                "batchId='" + batchId + '\'' +
                ", size=" + size() +
                ", totalAmount=" + totalAmount +
                '}';
    }
}




