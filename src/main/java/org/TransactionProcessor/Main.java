package org.TransactionProcessor;

import org.TransactionProcessor.model.Batch;
import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.service.BatchProcessorService;
import org.TransactionProcessor.util.FileReaderUtil;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Transaction Batch Processor ===");

        List<Transaction> transactions = FileReaderUtil.readTransactions("transaction_csv.csv");
        System.out.println("Total transactions loaded: " + transactions.size());

        BatchProcessorService batchService = new BatchProcessorService();
        List<Batch> batches = batchService.createBatches(transactions);

        System.out.println("\n=== Summary Report ===");
        System.out.println("Total Batches: " + batches.size());
        System.out.println("Total Transactions: " + transactions.size());

        double grandTotal = batches.stream()
                .mapToDouble(Batch::getTotalAmount)
                .sum();
        System.out.printf("Grand Total Amount: ₦%,.2f%n", grandTotal);

        System.out.println("Processing complete!");
    }
}
