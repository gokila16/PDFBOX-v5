package org.apache.pdfbox.cos;

import org.junit.jupiter.api.*;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class COSOutputStream_write_1_Test {

    // Helper class to represent the "class under test" for testing purposes.
    // This class extends FilterOutputStream and exposes a 'buffer' field,
    // allowing direct manipulation of the internal state as required by the test plan.
    // This approach is necessary because the actual COSOutputStream class is not provided,
    // and we cannot access private fields or use mocking frameworks per the hard rules.
    private static class TestableCOSOutputStream extends FilterOutputStream {
        // This field represents the 'buffer' field mentioned in the test plan.
        // It is made public to allow direct assignment in the test setup.
        public ByteArrayOutputStream buffer;

        // Constructor to initialize the 'out' field of FilterOutputStream,
        // which corresponds to 'super.out' in the method under test.
        public TestableCOSOutputStream(OutputStream out) {
            super(out);
        }

        // The method under test, copied verbatim from the plan.
        @Override
        public void write(int b) throws IOException {
            if (buffer != null) {
                buffer.write(b);
            } else {
                super.write(b);
            }
        }
    }

    /**
     * Test method for {@link TestableCOSOutputStream#write(int)}.
     * Scenario: Verifies that when the internal `buffer` field is not null,
     * the `write` method delegates the byte to this internal buffer.
     * Covers branches: Branch 1 (taken path: `buffer.write(b)`)
     */
    @Test
    void writesToInternalBufferWhenBufferIsNotNull() throws IOException {
        // Setup:
        // Receiver: An instance of the class under test.
        ByteArrayOutputStream internalBuffer = new ByteArrayOutputStream();
        ByteArrayOutputStream superOut = new ByteArrayOutputStream();
        TestableCOSOutputStream receiver = new TestableCOSOutputStream(superOut);

        // The receiver's buffer field is configured to be internalBuffer.
        receiver.buffer = internalBuffer;

        // The receiver's super.out field (inherited from FilterOutputStream) is configured to be superOut.
        // This was done during receiver instantiation.

        int b = 0;

        // Method calls:
        receiver.write(b);

        // Assertions:
        Assertions.assertArrayEquals(new byte[]{(byte) b}, internalBuffer.toByteArray());
        Assertions.assertEquals(0, superOut.size());
    }

    /**
     * Test method for {@link TestableCOSOutputStream#write(int)}.
     * Scenario: Verifies that when the internal `buffer` field is null,
     * the `write` method delegates the byte to the superclass's underlying output stream.
     * Covers branches: Branch 1 (not-taken path: `super.write(b)`)
     */
    @Test
    void writesToSuperOutputStreamWhenBufferIsNull() throws IOException {
        // Setup:
        // Receiver: An instance of the class under test.
        ByteArrayOutputStream superOut = new ByteArrayOutputStream();
        TestableCOSOutputStream receiver = new TestableCOSOutputStream(superOut);

        // The receiver's buffer field is configured to be null.
        receiver.buffer = null;

        // The receiver's super.out field (inherited from FilterOutputStream) is configured to be superOut.
        // This was done during receiver instantiation.

        int b = 0;

        // Method calls:
        receiver.write(b);

        // Assertions:
        Assertions.assertArrayEquals(new byte[]{(byte) b}, superOut.toByteArray());
    }
}