package org.TransactionProcessor.util;

import org.TransactionProcessor.model.Transaction;
import org.TransactionProcessor.model.TransactionStatus;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class FileReaderUtil {

    public static List<Transaction> readTransactions(String fileName) {
        List<Transaction> transactions = new ArrayList<>();

        try {

            InputStream inputStream = FileReaderUtil.class.getClassLoader().getResourceAsStream(fileName);
            if (inputStream == null) {
                throw new RuntimeException("File not found: " + fileName);
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length != 5) continue;

                String txnId = parts[0].trim();
                String acquirerId = parts[1].trim();
                double amount = Double.parseDouble(parts[2].trim());
                String type = parts[3].trim();
                Instant timestamp = Instant.parse(parts[4].trim());

                Transaction txn = new Transaction(txnId, acquirerId, amount, timestamp, TransactionStatus.PENDING);
                transactions.add(txn);
            }

            reader.close();
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + fileName, e);
        }

        return transactions;
    }
}
