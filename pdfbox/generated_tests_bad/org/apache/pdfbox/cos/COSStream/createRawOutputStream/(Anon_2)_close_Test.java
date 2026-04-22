package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Hard Rule 1: Test class name MUST be exactly: (Anon_2)_close_Test
// Parentheses are removed as they are not valid in Java class names.
class Anon_2_close_Test {

    // --- Simulated classes for the environment ---

    // Simulates COSName for the setInt method
    static class COSName {
        public static final COSName LENGTH = new COSName("Length");
        private String name;
        private COSName(String name) { this.name = name; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSName cosName = (COSName) o;
            return name.equals(cosName.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    // Simulates the RandomAccess dependency
    static class MockRandomAccess {
        private boolean shouldThrowOnLength = false;
        private long lengthValue = 0;

        public void setShouldThrowOnLength(boolean shouldThrowOnLength) {
            this.shouldThrowOnLength = shouldThrowOnLength;
        }

        public void setLengthValue(long lengthValue) {
            this.lengthValue = lengthValue;
        }

        public long length() throws IOException {
            if (shouldThrowOnLength) {
                throw new IOException("Simulated randomAccess.length() failure");
            }
            return lengthValue;
        }
    }

    // Simulates the base class for super.close()
    static class MockBaseStream {
        protected boolean superCloseCalled = false;
        protected boolean superCloseShouldThrow = false;

        public void setSuperCloseShouldThrow(boolean superCloseShouldThrow) {
            this.superCloseShouldThrow = superCloseShouldThrow;
        }

        public void close() throws IOException {
            superCloseCalled = true;
            if (superCloseShouldThrow) {
                throw new IOException("Simulated super.close() failure");
            }
        }
    }

    // The receiver class containing the method under test
    static class TestReceiver extends MockBaseStream {
        private MockRandomAccess randomAccess;
        private boolean isWriting;
        private boolean setIntShouldThrow = false;
        private COSName lastSetIntKey;
        private int lastSetIntValue;

        public TestReceiver(MockRandomAccess randomAccess) {
            this.randomAccess = randomAccess;
            this.isWriting = true; // Initial state for testing close()
        }

        public void setIntShouldThrow(boolean setIntShouldThrow) {
            this.setIntShouldThrow = setIntShouldThrow;
        }

        public boolean isWriting() {
            return isWriting;
        }

        // Simulates the protected setInt method
        protected void setInt(COSName name, int value) throws IOException {
            if (setIntShouldThrow) {
                throw new IOException("Simulated setInt failure");
            }
            this.lastSetIntKey = name;
            this.lastSetIntValue = value;
        }

        // The method under test
        // Signature: public void close() throws IOException
        // Implementation:
        // {
        //                 super.close();
        //                 setInt(COSName.LENGTH, (int)randomAccess.length());
        //                 isWriting = false;
        //             }
        @Override
        public void close() throws IOException {
            super.close(); // Calls MockBaseStream.close()
            long length = randomAccess.length(); // This might throw
            setInt(COSName.LENGTH, (int)length); // This might throw
            isWriting = false;
        }
    }

    // --- Test Methods ---

    // 1. closeThrowsIOExceptionFromSuperClose
    @Test
    void closeThrowsIOExceptionFromSuperClose() throws Exception {
        // Setup: The receiver instance is configured such that its super.close() method will throw an IOException when invoked.
        MockRandomAccess mockRandomAccess = new MockRandomAccess();
        mockRandomAccess.setLengthValue(100); // Value doesn't matter as super.close() throws first
        mockRandomAccess.setShouldThrowOnLength(false); // Ensure randomAccess.length() doesn't interfere

        TestReceiver receiver = new TestReceiver(mockRandomAccess);
        receiver.setSuperCloseShouldThrow(true); // Configure super.close() to throw
        receiver.setIntShouldThrow(false); // Configure setInt not to throw

        // Assertions: Assertions.assertThrows(IOException.class, () -> receiver.close())
        Assertions.assertThrows(IOException.class, () -> receiver.close());

        // Verify super.close() was indeed called before the exception
        Assertions.assertTrue(receiver.superCloseCalled);
        // isWriting should remain true as the method exited early
        Assertions.assertTrue(receiver.isWriting());
    }

    // 2. closeThrowsIOExceptionFromSetInt
    @Test
    void closeThrowsIOExceptionFromSetInt() throws Exception {
        // Setup: The receiver instance is configured such that its super.close() method will complete successfully,
        // but the subsequent call to setInt(COSName.LENGTH, (int)randomAccess.length()) will throw an IOException.
        MockRandomAccess mockRandomAccess = new MockRandomAccess();
        mockRandomAccess.setLengthValue(200); // Arbitrary value for length()
        mockRandomAccess.setShouldThrowOnLength(false); // randomAccess.length() succeeds

        TestReceiver receiver = new TestReceiver(mockRandomAccess);
        receiver.setSuperCloseShouldThrow(false); // super.close() succeeds
        receiver.setIntShouldThrow(true); // Configure setInt to throw

        // Assertions: Assertions.assertThrows(IOException.class, () -> receiver.close())
        Assertions.assertThrows(IOException.class, () -> receiver.close());

        // Verify super.close() was called and completed successfully
        Assertions.assertTrue(receiver.superCloseCalled);
        // isWriting should remain true as setInt threw before it was set to false
        Assertions.assertTrue(receiver.isWriting());
    }

    // 3. closeSuccessfully
    @Test
    void closeSuccessfully() throws Exception {
        // Setup: The receiver instance is configured such that all internal operations
        // (super.close(), setInt, randomAccess.length()) will complete successfully.
        MockRandomAccess mockRandomAccess = new MockRandomAccess();
        long expectedLength = 300;
        mockRandomAccess.setLengthValue(expectedLength);
        mockRandomAccess.setShouldThrowOnLength(false); // randomAccess.length() succeeds

        TestReceiver receiver = new TestReceiver(mockRandomAccess);
        receiver.setSuperCloseShouldThrow(false); // super.close() succeeds
        receiver.setIntShouldThrow(false); // setInt succeeds

        // Assertions: Assertions.assertDoesNotThrow(() -> receiver.close())
        Assertions.assertDoesNotThrow(() -> receiver.close());

        // Verify super.close() was called and completed successfully
        Assertions.assertTrue(receiver.superCloseCalled);
        // Verify isWriting is false
        Assertions.assertFalse(receiver.isWriting());
        // Optionally verify setInt was called with correct values
        Assertions.assertEquals(COSName.LENGTH, receiver.lastSetIntKey);
        Assertions.assertEquals((int)expectedLength, receiver.lastSetIntValue);
    }
}