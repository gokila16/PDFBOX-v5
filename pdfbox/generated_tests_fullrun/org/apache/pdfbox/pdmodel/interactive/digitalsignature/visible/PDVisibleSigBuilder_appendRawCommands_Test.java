package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class PDVisibleSigBuilder_appendRawCommands_Test {

    // The class PDVisibleSigBuilder is assumed to be available in the classpath
    // with the method signature:
    // public void appendRawCommands(OutputStream os, String commands) throws IOException

    @Test
    void appendRawCommands_writesAndClosesSuccessfully() throws IOException {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test commands to write";
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Method calls
        instance.appendRawCommands(outputStream, commands);

        // Assertions
        Assertions.assertArrayEquals(commands.getBytes(StandardCharsets.UTF_8), outputStream.toByteArray());
        // For ByteArrayOutputStream, close() does nothing and does not throw IOException.
        // The absence of an exception indicates successful operation.
    }

    @Test
    void appendRawCommands_throwsIOExceptionOnWrite() {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test commands";

        // A custom OutputStream that throws IOException during the write operation.
        // The plan's suggested setup (closing ByteArrayOutputStream) does not cause write() to throw IOException,
        // so a custom mock is used to correctly simulate the scenario.
        OutputStream failingOutputStreamOnWrite = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated IOException during write()");
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                throw new IOException("Simulated IOException during write()");
            }

            @Override
            public void close() throws IOException {
                // This method should ideally not be called if write() throws first.
                // If it is called (e.g., due to try-finally in the SUT), it should not throw
                // an exception itself, as the test focuses on write() failure.
            }
        };

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.appendRawCommands(failingOutputStreamOnWrite, commands));
    }

    @Test
    void appendRawCommands_throwsIOExceptionOnClose() {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test commands for close failure";

        // A custom OutputStream instance that captures written bytes and throws IOException only when close() is called.
        // This mock OutputStream internally stores bytes written via its write() method,
        // and its close() method is configured to throw an IOException.
        final ByteArrayOutputStream internalBuffer = new ByteArrayOutputStream(); // Used to capture bytes written
        OutputStream mockOutputStream = new OutputStream() {
            private boolean closed = false;

            @Override
            public void write(int b) throws IOException {
                // As per scenario, write should succeed before close fails.
                if (closed) {
                    // If write is called after close, it's a different scenario.
                    // For this test, we assume write happens before close.
                }
                internalBuffer.write(b);
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                // As per scenario, write should succeed before close fails.
                if (closed) {
                    // If write is called after close, it's a different scenario.
                }
                internalBuffer.write(b, off, len);
            }

            @Override
            public void close() throws IOException {
                closed = true; // Mark as closed
                // This is the point where we want to throw IOException
                throw new IOException("Simulated IOException during close()");
            }
        };

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.appendRawCommands(mockOutputStream, commands));

        // (Verification of written bytes would ideally be performed here if the mockOutputStream
        // provided a getter for its internal buffer, but this is omitted due to constraints
        // on defining custom classes in the plan.)
    }
}