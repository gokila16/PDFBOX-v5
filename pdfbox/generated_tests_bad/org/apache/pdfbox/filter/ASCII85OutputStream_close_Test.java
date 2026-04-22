import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

// Helper class to simulate the OutputStream wrapped by ASCII85OutputStream
class MockOutputStream extends OutputStream {
    private boolean flushCalled = false;
    private boolean closeCalled = false;

    @Override
    public void write(int b) throws IOException {
        // No-op for testing purposes
    }

    @Override
    public void flush() throws IOException {
        flushCalled = true;
    }

    @Override
    public void close() throws IOException {
        closeCalled = true;
    }

    public boolean isFlushCalled() {
        return flushCalled;
    }

    public boolean isCloseCalled() {
        return closeCalled;
    }
}

// Helper class for MockOutputStream where flush() throws IOException
class ThrowingFlushMockOutputStream extends MockOutputStream {
    @Override
    public void flush() throws IOException {
        super.flush(); // Record that flush was called
        throw new IOException("Simulated wrapped OutputStream flush failure");
    }
}

// Helper class for MockOutputStream where close() throws IOException
class ThrowingCloseMockOutputStream extends MockOutputStream {
    @Override
    public void close() throws IOException {
        super.close(); // Record that close was called
        throw new IOException("Simulated wrapped OutputStream close failure");
    }
}

// Minimal representation of ASCII85OutputStream for testing its close() method.
// It extends FilterOutputStream and includes the fields accessed in the finally block.
class ASCII85OutputStream extends FilterOutputStream {
    // These fields are accessed in the finally block of close()
    protected byte[] indata;
    protected byte[] outdata;

    public ASCII85OutputStream(OutputStream out) {
        super(out);
        // Initialize fields to non-null for testing the finally block's nulling behavior
        this.indata = new byte[1];
        this.outdata = new byte[1];
    }

    // Override flush to allow custom behavior in subclasses or to let super.flush() call wrapped stream's flush()
    @Override
    public void flush() throws IOException {
        super.flush(); // Calls FilterOutputStream.flush(), which calls this.out.flush()
    }

    // The method under test
    @Override
    public void close() throws IOException {
        try {
            flush(); // This calls ASCII85OutputStream.flush()
            super.close(); // This calls FilterOutputStream.close()
        } finally {
            indata = outdata = null;
        }
    }

    // Helper method to check if indata/outdata were nulled
    public boolean areBuffersNull() {
        return indata == null && outdata == null;
    }
}

public class ASCII85OutputStream_close_Test {

    @Test
    void closeSuccessfully() throws IOException {
        // Setup: Pre-existing instance of the class under test, configured such that its
        // flush() method and its super.close() method execute without throwing IOException.
        MockOutputStream mockOut = new MockOutputStream();
        ASCII85OutputStream instance = new ASCII85OutputStream(mockOut);

        // Ensure buffers are initialized before close()
        Assertions.assertNotNull(instance.indata, "indata should be initialized before close.");
        Assertions.assertNotNull(instance.outdata, "outdata should be initialized before close.");

        // Method calls: instance.close()
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.close())
        Assertions.assertDoesNotThrow(() -> instance.close());

        // Verify that the wrapped OutputStream's flush() and close() were called
        Assertions.assertTrue(mockOut.isFlushCalled(), "Wrapped OutputStream flush() should have been called.");
        Assertions.assertTrue(mockOut.isCloseCalled(), "Wrapped OutputStream close() should have been called.");

        // Verify that the finally block executed and nulled the buffers
        Assertions.assertTrue(instance.areBuffersNull(), "indata and outdata should be nulled in finally block.");
    }

    @Test
    void closeThrowsIOExceptionWhenFlushFails() throws Exception {
        // Scenario: Verifies that an IOException thrown by flush() is propagated when closing the stream.
        // Setup: Pre-existing instance of the class under test, configured such that its flush() method
        // throws an IOException. This implies the wrapped OutputStream's flush() method throws IOException.
        MockOutputStream mockOut = new ThrowingFlushMockOutputStream();
        ASCII85OutputStream instance = new ASCII85OutputStream(mockOut);

        // Ensure buffers are initialized before close()
        Assertions.assertNotNull(instance.indata, "indata should be initialized before close.");
        Assertions.assertNotNull(instance.outdata, "outdata should be initialized before close.");

        // Method calls: instance.close()
        // Assertions: Assertions.assertThrows(IOException.class, () -> instance.close())
        Assertions.assertThrows(IOException.class, () -> instance.close());

        // Verify that the wrapped OutputStream's flush() was called (as it's the cause of the failure)
        Assertions.assertTrue(mockOut.isFlushCalled(), "Wrapped OutputStream flush() should have been called.");
        // Verify that super.close() was NOT called because flush() failed
        Assertions.assertFalse(mockOut.isCloseCalled(), "Wrapped OutputStream close() should NOT have been called.");

        // Verify that the finally block executed and nulled the buffers
        Assertions.assertTrue(instance.areBuffersNull(), "indata and outdata should be nulled in finally block.");
    }

    @Test
    void closeThrowsIOExceptionWhenSuperCloseFails() throws Exception {
        // Scenario: Verifies that an IOException thrown by super.close() is propagated when closing the stream,
        // after flush() succeeds.
        // Setup: Pre-existing instance of the class under test, configured such that its flush() method succeeds,
        // but super.close() throws an IOException. This implies the wrapped OutputStream's close() method throws IOException.
        MockOutputStream mockOut = new ThrowingCloseMockOutputStream();
        ASCII85OutputStream instance = new ASCII85OutputStream(mockOut);

        // Ensure buffers are initialized before close()
        Assertions.assertNotNull(instance.indata, "indata should be initialized before close.");
        Assertions.assertNotNull(instance.outdata, "outdata should be initialized before close.");

        // Method calls: instance.close()
        // Assertions: Assertions.assertThrows(IOException.class, () -> instance.close())
        Assertions.assertThrows(IOException.class, () -> instance.close());

        // Verify that the wrapped OutputStream's flush() was called (by ASCII85OutputStream.flush())
        Assertions.assertTrue(mockOut.isFlushCalled(), "Wrapped OutputStream flush() should have been called.");
        // Verify that the wrapped OutputStream's close() was called (by FilterOutputStream.close(), which then threw)
        Assertions.assertTrue(mockOut.isCloseCalled(), "Wrapped OutputStream close() should have been called.");

        // Verify that the finally block executed and nulled the buffers
        Assertions.assertTrue(instance.areBuffersNull(), "indata and outdata should be nulled in finally block.");
    }
}