package com.banking.util;

import com.banking.model.Transaction;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileUtil {

    private static final String CSV_HEADER = "transactionId,accountId,type,amount,timestamp";

    /**
     * try-with-resources: BufferedWriter/FileWriter implement Closeable,
     * so declaring them in the try(...) parentheses guarantees close() is
     * called automatically — even if an exception is thrown mid-write.
     * Without this, a forgotten writer.close() would leak a file handle.
     *
     * We catch IOException here (rather than pushing it up) because a
     * failed export is not fatal to the running application — we can log
     * it and let the user keep using the app, rather than crashing.
     */
    public static void writeTransactionsToCsv(String filePath, List<Transaction> transactions) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (Transaction txn : transactions) {
                writer.write(txn.toCsvRow());
                writer.newLine();
            }
            System.out.println("Exported " + transactions.size() + " transactions to " + filePath);
        } catch (IOException e) {
            // In a learning project, printing is fine. In production code
            // you'd use a logger and likely rethrow a custom unchecked
            // exception so the caller knows the export failed.
            System.err.println("Failed to write transactions to file: " + e.getMessage());
        }
    }
}
