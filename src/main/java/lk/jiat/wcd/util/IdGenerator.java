package lk.jiat.wcd.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {

    private static final AtomicInteger TX_SEQ = new AtomicInteger(1000);
    private static final AtomicInteger ACC_SEQ = new AtomicInteger(100000);

    private IdGenerator() {
    }

    public static String nextTransactionId() {
        return "TX-" + TX_SEQ.incrementAndGet();
    }

    public static String nextAccountNumber() {
        return "AC-" + ACC_SEQ.incrementAndGet();
    }
}