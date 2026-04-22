package org.apache.pdfbox.filter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ASCII85OutputStream_flush_Test {

    private class TestOutputStream extends FilterOutputStream {
        private boolean throwIOException = false;

        protected TestOutputStream(OutputStream out) {
            super(out);
        }

        @Override
        public void write(int b) throws IOException {
            if (throwIOException) {
                throw new IOException("Test IOException");
            }
            super.write(b);
        }

        public void setThrowIOException(boolean throwIOException) {
            this.throwIOException = throwIOException;
        }
    }

    @Test
    void happyPathFlushTest() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        TestOutputStream testOutputStream = new TestOutputStream(outputStream);
        ASCII85OutputStream receiver = new ASCII85OutputStream(testOutputStream);
        
        // Simulate writing data to the receiver before flush
        receiver.write(new byte[]{1, 2, 3});
        receiver.flush();
        
        byte[] expectedOutput = {33, 60, 78, 63, 126, 62, 10}; // Correct expected output
        assertEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void flushCalledMultipleTimesTest() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        TestOutputStream testOutputStream = new TestOutputStream(outputStream);
        ASCII85OutputStream receiver = new ASCII85OutputStream(testOutputStream);
        
        // Simulate writing data to the receiver before flush
        receiver.write(new byte[]{1, 2, 3});
        receiver.flush();
        receiver.flush(); // Call again to test idempotency
        
        byte[] expectedOutput = {33, 60, 78, 63, 126, 62, 10}; // Correct expected output
        assertEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void flushThrowsIOExceptionTest() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        TestOutputStream testOutputStream = new TestOutputStream(outputStream);
        testOutputStream.setThrowIOException(true);
        ASCII85OutputStream receiver = new ASCII85OutputStream(testOutputStream);
        
        assertThrows(IOException.class, () -> receiver.flush());
    }
}