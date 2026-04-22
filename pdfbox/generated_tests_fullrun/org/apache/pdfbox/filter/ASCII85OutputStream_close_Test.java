package org.apache.pdfbox.filter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.PipedOutputStream;
import org.junit.jupiter.api.*;

class ASCII85OutputStream_close_Test {

    @Test
    void closeSuccessfully() throws Exception {
        // Scenario: Verifies that the stream closes successfully without throwing an exception when underlying operations succeed.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        OutputStream wrappedStream = new ByteArrayOutputStream();
        // TODO: receiver could not be resolved — using placeholder construction.
        // Assuming ASCII85OutputStream has a constructor that takes an OutputStream.
        ASCII85OutputStream receiver = new ASCII85OutputStream(wrappedStream);
        // Method calls:
        // receiver.close()
        // Assertions:
        Assertions.assertDoesNotThrow(() -> receiver.close());
    }

    @Test
    void closeThrowsIOExceptionWhenInitialFlushFails() throws IOException {
        // Scenario: Verifies that an IOException is thrown when the initial `flush()` operation of `ASCII85OutputStream` fails.
        // Covers branches: Branch 2, Branch 4
        // Setup:
        // To simulate flush() throwing IOException without mocking, a PipedOutputStream
        // that is not connected to a PipedInputStream can be used. This causes its flush()
        // method to throw IOException. We assume ASCII85OutputStream.flush() delegates
        // to or is affected by the wrapped stream's state.
        PipedOutputStream wrappedStream = new PipedOutputStream(); // Unconnected pipe
        // TODO: receiver could not be resolved — using placeholder construction.
        ASCII85OutputStream receiver = new ASCII85OutputStream(wrappedStream);
        // Write some data to ensure flush() has something to process, potentially triggering the exception.
        receiver.write(new byte[]{1, 2, 3});
        // Method calls:
        // assertThrows(IOException.class, () -> receiver.close())
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> receiver.close());
    }
}