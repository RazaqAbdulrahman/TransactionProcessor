package org.TransactionProcessor;

import org.TransactionProcessor.model.Batch;
import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.model.TransactionStatus;
import org.TransactionProcessor.service.BatchProcessorService;
import org.TransactionProcessor.service.TransactionService;
import org.TransactionProcessor.util.FileReaderUtil;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Transaction Batch Processor ===");

        List<Transaction> transactions = FileReaderUtil.readTransactions("transaction_csv.csv");
        System.out.println("Total transactions loaded: " + transactions.size());

        BatchProcessorService batchService = new BatchProcessorService();
        List<Batch> batches = batchService.createBatches(transactions);

        TransactionService txnService = new TransactionService();
        for (Batch batch : batches) {
            System.out.println("\n--- Processing " + batch.getBatchId() + " ---");
            txnService.processBatchAsync(batch);
        }

        System.out.println("\n=== Summary Report ===");

        System.out.println("Total Transactions: " + transactions.size());

        long successCount = transactions.stream()
                .filter(t -> t.getStatus() == TransactionStatus.SUCCESS)
                .count();

        long failedCount = transactions.stream()
                .filter(t -> t.getStatus() == TransactionStatus.FAILED)
                .count();

        System.out.println(" - Success: " + successCount);
        System.out.println(" - Failed: " + failedCount);

        Map<String, Double> acquirerTotals = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getAcquirerId,
                        Collectors.summingDouble(Transaction::getAmount)
                ));

        System.out.println("\nTop 3 Acquirers by Amount:");
        acquirerTotals.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(entry ->
                        System.out.printf(" %s - ₦%,.2f%n", entry.getKey(), entry.getValue())
                );

        System.out.println("\nProcessing complete!");
    }
}
