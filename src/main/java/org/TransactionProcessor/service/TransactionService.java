package org.TransactionProcessor.service;

import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.model.Batch;

public class TransactionService {


        public void addTransaction(Batch batch, Transaction transaction) {
            batch.getTransactions().add(transaction);
            System.out.println("Transaction " + transaction.getTransactionId() + " added to batch " + batch.getBatchId());
        }

        public boolean validateTransaction(Transaction transaction) {
            return transaction.getAmount() > 0;
        }

        public void printTransactions(Batch batch) {
            System.out.println("Transactions in batch " + batch.getBatchId() + ":");
            for (Transaction t : batch.getTransactions()) {
                System.out.println(" - " + t.getTransactionId() + " | " + t.getAmount() + " | " + t.getStatus());
            }
        }
    }

