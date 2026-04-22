package org.apache.pdfbox.filter;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class ASCII85OutputStream_flush_Test {

    @Test
    public void testFlushWithSomeData() throws IOException {
        // Scenario: Write some data, then flush, and verify the encoded output including the terminator.
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(actualOutput)) {
            String inputString = "Hello, World!";
            ascii85Out.write(inputString.getBytes());
            ascii85Out.flush();
        }

        // Expected ASCII85 encoding for "Hello, World!" followed by the terminator "~>\n"
        // "Hello, World!" -> "87c(oDh>BcBf*W" (standard ASCII85)
        String expectedOutput = "87c(oDh>BcBf*W~>\n";
        Assertions.assertEquals(expectedOutput, actualOutput.toString("US-ASCII"));
    }

    @Test
    public void testFlushWithNoData() throws IOException {
        // Scenario: Flush an empty stream and verify only the terminator is written.
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(actualOutput)) {
            ascii85Out.flush();
        }

        // Expected output is just the terminator "~>\n"
        String expectedOutput = "~>\n";
        Assertions.assertEquals(expectedOutput, actualOutput.toString("US-ASCII"));
    }

    @Test
    public void testFlushMultipleTimes() throws IOException {
        // Scenario: Verify that flushing multiple times after writing data results in only one terminator sequence.
        // The internal 'flushed' flag should prevent subsequent flush calls from writing more.
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        ASCII85OutputStream ascii85Out = new ASCII85OutputStream(actualOutput); // Don't use try-with-resources yet to control close()
        try {
            String inputString = "Test";
            ascii85Out.write(inputString.getBytes());
            ascii85Out.flush(); // First flush
            
            // The internal 'flushed' flag should prevent the second flush from writing anything more.
            ascii85Out.flush(); // Second flush
        } finally {
            ascii85Out.close(); // Ensure stream is closed; this will also call flush() internally, which should also do nothing.
        }

        String expectedOutput = "GA(C~>\n"; // "Test" -> "GA(C"
        Assertions.assertEquals(expectedOutput, actualOutput.toString("US-ASCII"));
        // If the output is correct and only contains one terminator, it implies the 'flushed' mechanism worked.
    }

    @Test
    public void testFlushThrowsIOExceptionDuringDataWrite() throws IOException {
        // Scenario: Verify flush() throws an IOException if an error occurs while writing transformed data to the underlying stream.
        OutputStream throwingOut = new OutputStream() {
            private int flushWriteCount = 0; // Counts writes initiated by the flush() method
            @Override
            public void write(int b) throws IOException {
                // This write method is called by ASCII85OutputStream.write(int b) and by ASCII85OutputStream.flush()
                // We want to simulate an error *during* the flush operation's writing of encoded data.
                // The ASCII85OutputStream.write(byte[] b) method (which is called by write(String.getBytes()))
                // buffers data and does not write to the underlying stream until flush() or buffer is full.
                // So, the first write to the underlying 'out' stream will be from flush().
                flushWriteCount++;
                if (flushWriteCount == 1) { // Throw on the very first byte written by flush()
                    throw new IOException("Simulated write error during data output from flush()");
                }
                // For a throwing stream, we don't need to store the bytes, just throw.
            }
            // Override write(byte[] b, int off, int len) to ensure it also throws if called
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                flushWriteCount++;
                if (flushWriteCount == 1) {
                    throw new IOException("Simulated write error during data output from flush()");
                }
            }
            @Override
            public void flush() throws IOException {
                // Do nothing, as we are testing write errors, not flush errors of the underlying stream.
            }
        };

        ASCII85OutputStream ascii85Out = new ASCII85OutputStream(throwingOut);
        
        Assertions.assertThrows(IOException.class, () -> {
            ascii85Out.write("A".getBytes()); // This will buffer 'A'
            ascii85Out.flush(); // This will attempt to encode 'A' and write the result, triggering the exception.
        });
    }

    @Test
    public void testFlushThrowsIOExceptionDuringTerminatorWrite() throws IOException {
        // Scenario: Verify flush() throws an IOException if an error occurs while writing the terminator sequence.
        OutputStream throwingOut = new OutputStream() {
            private int flushWriteCount = 0; // Counts writes initiated by the flush() method
            @Override
            public void write(int b) throws IOException {
                flushWriteCount++;
                if (flushWriteCount == 1) { // Throw on the very first byte written by flush() (which will be the terminator)
                    throw new IOException("Simulated write error during terminator output from flush()");
                }
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                flushWriteCount++;
                if (flushWriteCount == 1) {
                    throw new IOException("Simulated write error during terminator output from flush()");
                }
            }
            @Override
            public void flush() throws IOException {
                // Do nothing
            }
        };

        ASCII85OutputStream ascii85Out = new ASCII85OutputStream(throwingOut);
        
        Assertions.assertThrows(IOException.class, () -> {
            // No data written, so flush will immediately try to write the terminator sequence.
            // The mockOut will throw on the first byte of the terminator sequence.
            ascii85Out.flush();
        });
    }
}