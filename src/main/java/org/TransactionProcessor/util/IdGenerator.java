package org.TransactionProcessor.util;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public final class IdGenerator {
    private static final AtomicLong batchSeq = new AtomicLong(1L);

    private IdGenerator() {}

    public static String newTransactionId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String newBatchId() {
        return "BATCH-" + batchSeq.getAndIncrement();
    }
}
