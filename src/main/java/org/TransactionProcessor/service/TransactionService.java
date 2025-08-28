package org.TransactionProcessor.service;

import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.model.Batch;
import org.TransactionProcessor.model.TransactionStatus;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class TransactionService {

    private final Random random = new Random();

    public void addTransaction(Batch batch, Transaction transaction) {
        batch.getTransactions().add(transaction);
        System.out.println("Transaction " + transaction.getTransactionId() +
                " added to batch " + batch.getBatchId());
    }

    public boolean validateTransaction(Transaction transaction) {
        return transaction.getAmount() > 0;
    }

    public void printTransactions(Batch batch) {
        System.out.println("Transactions in batch " + batch.getBatchId() + ":");
        for (Transaction t : batch.getTransactions()) {
            System.out.println(" - " + t.getTransactionId() +
                    " | " + t.getAmount() +
                    " | " + t.getStatus());
        }
    }

    public CompletableFuture<Void> processTransactionAsync(Transaction transaction) {
        return CompletableFuture.runAsync(() -> {
            try {

                TimeUnit.MILLISECONDS.sleep(200 + random.nextInt(300));

                if (random.nextBoolean()) {
                    transaction.setStatus(TransactionStatus.SUCCESS);
                } else {
                    transaction.setStatus(TransactionStatus.FAILED);
                }

                System.out.println("Processed " + transaction.getTransactionId() +
                        " -> " + transaction.getStatus());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    public void processBatchAsync(Batch batch) {
        List<CompletableFuture<Void>> futures = batch.getTransactions().stream()
                .map(this::processTransactionAsync)
                .toList();


        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("Batch " + batch.getBatchId() + " fully processed!");
    }
}


