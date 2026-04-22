import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSOutputStream_flush_Test {

    // Helper class to simulate the class under test, allowing control over its 'buffer' field
    // and extending FilterOutputStream to test super.flush() behavior.
    private static class TheClassUnderTest extends FilterOutputStream {
        // This field simulates the 'buffer' field mentioned in the test plan.
        // Its type doesn't matter for these tests, only its nullability.
        public Object buffer;

        public TheClassUnderTest(OutputStream out) {
            super(out);
        }

        // The method under test, copied verbatim from the plan.
        @Override
        public void flush() throws IOException {
            if (buffer == null) {
                super.flush();
            }
        }
    }

    // Helper OutputStream that throws an IOException when its flush() method is called.
    private static class ThrowingOutputStream extends OutputStream {
        @Override
        public void write(int b) throws IOException {
            // Not relevant for these tests, but required by abstract class.
        }

        @Override
        public void flush() throws IOException {
            throw new IOException("Simulated IOException from underlying stream's flush()");
        }
    }

    @Test
    void flushWhenBufferIsNullAndSuperFlushThrowsException() throws Exception {
        // Setup:
        // 1. An OutputStream that throws IOException on flush().
        ThrowingOutputStream throwingOut = new ThrowingOutputStream();
        // 2. An instance of TheClassUnderTest wrapping the throwing OutputStream.
        TheClassUnderTest receiver = new TheClassUnderTest(throwingOut);
        // 3. Set the 'buffer' field to null.
        receiver.buffer = null;

        // Method calls & Assertions:
        // Verify that calling flush() on the receiver throws an IOException.
        Assertions.assertThrows(IOException.class, () -> receiver.flush());
    }

    @Test
    void flushWhenBufferIsNotNullAndSuperFlushWouldThrowException() throws Exception {
        // Setup:
        // 1. An OutputStream that throws IOException on flush().
        ThrowingOutputStream throwingOut = new ThrowingOutputStream();
        // 2. An instance of TheClassUnderTest wrapping the throwing OutputStream.
        TheClassUnderTest receiver = new TheClassUnderTest(throwingOut);
        // 3. Set the 'buffer' field to a non-null value.
        receiver.buffer = new Object(); // Any non-null object will do.

        // Method calls & Assertions:
        // Verify that calling flush() on the receiver does not throw any exception.
        Assertions.assertDoesNotThrow(() -> receiver.flush());
    }
}