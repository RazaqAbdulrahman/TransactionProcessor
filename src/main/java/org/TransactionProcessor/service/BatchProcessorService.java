package org.TransactionProcessor.service;

import org.TransactionProcessor.model.Batch;
import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.util.IdGenerator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BatchProcessorService {

    private static final int MAX_TXNS_PER_BATCH = 100;
    private static final double BATCH_AMOUNT_LIMIT = 1_000_000.0;

    public List<Batch> createBatches(List<Transaction> allTransactions) {
        List<Batch> batches = new ArrayList<>();

        List<Transaction> sorted = allTransactions.stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());

        Batch current = null;

        for (Transaction txn : sorted) {

            if (current == null) {
                current = new Batch(IdGenerator.newBatchId());
            }


            if (current.size() >= MAX_TXNS_PER_BATCH ||
                    current.getTotalAmount() >= BATCH_AMOUNT_LIMIT) {
                printBatchCreated(current, batches.size() + 1);
                batches.add(current);
                current = new Batch(IdGenerator.newBatchId());
            }

            current.addTransaction(txn);
        }

        if (current != null && current.size() > 0) {
            printBatchCreated(current, batches.size() + 1);
            batches.add(current);
        }

        return batches;
    }

    private void printBatchCreated(Batch batch, int index) {
        System.out.printf("Batch %d created with %d transactions (Total ₦%,.2f)%n",
                index, batch.size(), batch.getTotalAmount());
    }
}


