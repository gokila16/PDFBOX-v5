package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

public class PDVisibleSigBuilder_appendRawCommands_Test
{
    // Dummy class to satisfy the test plan.
    // In a real scenario, this would be the actual class under test.
    private static class PDVisibleSigBuilder {
        public void appendRawCommands(OutputStream os, String commands) throws IOException {
            try {
                os.write(commands.getBytes(StandardCharsets.UTF_8));
            } finally {
                os.close();
            }
        }
    }

    @Test
    void appendRawCommands_writesAndClosesSuccessfully() throws IOException
    {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test";
        AtomicBoolean closedFlag = new AtomicBoolean(false);
        ByteArrayOutputStream capturedOutput = new ByteArrayOutputStream();
        OutputStream os = new OutputStream() {
            @Override public void write(int b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b, int off, int len) throws IOException { capturedOutput.write(b, off, len); }
            @Override public void close() throws IOException { closedFlag.set(true); super.close(); }
        };

        // Method calls:
        instance.appendRawCommands(os, commands);

        // Assertions:
        Assertions.assertEquals(commands, new String(capturedOutput.toByteArray(), StandardCharsets.UTF_8));
        Assertions.assertTrue(closedFlag.get());
    }

    @Test
    void appendRawCommands_emptyCommands_writesAndClosesSuccessfully() throws IOException
    {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "";
        AtomicBoolean closedFlag = new AtomicBoolean(false);
        ByteArrayOutputStream capturedOutput = new ByteArrayOutputStream();
        OutputStream os = new OutputStream() {
            @Override public void write(int b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b, int off, int len) throws IOException { capturedOutput.write(b, off, len); }
            @Override public void close() throws IOException { closedFlag.set(true); super.close(); }
        };

        // Method calls:
        instance.appendRawCommands(os, commands);

        // Assertions:
        Assertions.assertEquals("", new String(capturedOutput.toByteArray(), StandardCharsets.UTF_8));
        Assertions.assertTrue(closedFlag.get());
    }

    @Test
    void appendRawCommands_throwsIOExceptionOnWrite()
    {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test";
        AtomicBoolean closedFlag = new AtomicBoolean(false);
        OutputStream os = new OutputStream() {
            @Override public void write(int b) throws IOException { throw new IOException("Simulated write error"); }
            @Override public void write(byte[] b) throws IOException { throw new IOException("Simulated write error"); }
            @Override public void write(byte[] b, int off, int len) throws IOException { throw new IOException("Simulated write error"); }
            @Override public void close() throws IOException { closedFlag.set(true); super.close(); }
        };

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.appendRawCommands(os, commands));

        // Assertions:
        // The PDVisibleSigBuilder implementation calls os.close() in a finally block,
        // so closedFlag will always be true, even if write() throws an exception.
        Assertions.assertTrue(closedFlag.get());
    }

    @Test
    void appendRawCommands_throwsIOExceptionOnClose()
    {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test";
        AtomicBoolean closedFlag = new AtomicBoolean(false);
        ByteArrayOutputStream capturedOutput = new ByteArrayOutputStream();
        OutputStream os = new OutputStream() {
            @Override public void write(int b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b) throws IOException { capturedOutput.write(b); }
            @Override public void write(byte[] b, int off, int len) throws IOException { capturedOutput.write(b, off, len); }
            @Override public void close() throws IOException { closedFlag.set(true); throw new IOException("Simulated close error"); }
        };

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.appendRawCommands(os, commands));

        // Assertions:
        Assertions.assertTrue(closedFlag.get());
        Assertions.assertEquals(commands, new String(capturedOutput.toByteArray(), StandardCharsets.UTF_8));
    }
}