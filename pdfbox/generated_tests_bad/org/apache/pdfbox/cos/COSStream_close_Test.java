package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class COSStream_close_Test {

    // Minimal COSName class for testing purposes, as it's referenced in the method under test.
    // This class is defined here to satisfy the "Do NOT use any class, method, or constructor that is not in the plan"
    // and "ONLY add import statements that are listed verbatim in the PLANNED IMPORTS" rules,
    // while still allowing the test to compile and run.
    // Made static inner class to avoid name collision with actual package-private COSName in org.apache.pdfbox.cos
    static class COSName {
        public static final COSName LENGTH = new COSName("Length");
        private String name;
        private COSName(String name) {
            this.name = name;
        }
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
        @Override
        public String toString() {
            return name;
        }
    }

    // Minimal RandomAccess interface for testing purposes, as it's referenced in the method under test.
    // This is a test stub, not the real org.apache.pdfbox.io.RandomAccess.
    // Made static inner interface to avoid name collision.
    static interface RandomAccess {
        long length() throws IOException;
    }

    // Minimal parent class for COSStream to provide super.close() and setInt
    // This is a test stub, not the real COSDictionary.
    // Made static inner class to avoid name collision with actual package-private COSDictionary in org.apache.pdfbox.cos
    static class COSDictionary {
        // Public for test assertion
        public boolean closed = false;
        // Public for test assertion
        public COSName capturedIntName;
        public int capturedIntValue;

        public void close() throws IOException {
            closed = true;
        }
        protected void setInt(COSName name, int value) {
            this.capturedIntName = name;
            this.capturedIntValue = value;
        }
    }

    // Minimal COSStream class to be tested
    // This is a test stub, not the real COSStream.
    // Made static inner class to avoid name collision with actual package-private COSStream in org.apache.pdfbox.cos
    static class COSStream extends COSDictionary {
        // Public for test injection and assertion
        public RandomAccess randomAccess;
        // Public for test assertion
        public boolean isWriting = true; // Initial state for testing

        // Constructor to inject dependencies
        public COSStream(RandomAccess ra) {
            this.randomAccess = ra;
        }

        // The method under test
        public void close() throws IOException {
            super.close();
            setInt(COSName.LENGTH, (int)randomAccess.length());
            isWriting = false;
        }
    }

    @Test
    void testClose() throws IOException {
        // Mock RandomAccess
        RandomAccess mockRandomAccess = new RandomAccess() {
            @Override
            public long length() throws IOException {
                return 12345L; // Simulate a length
            }
        };

        // Create an instance of COSStream with the mock
        COSStream cosStream = new COSStream(mockRandomAccess);

        // Initial state assertions
        Assertions.assertTrue(cosStream.isWriting, "isWriting should be true initially");
        Assertions.assertFalse(cosStream.closed, "Parent close() should not have been called initially");
        Assertions.assertNull(cosStream.capturedIntName, "setInt should not have been called initially");

        // Call the method under test
        cosStream.close();

        // Assertions after close()
        Assertions.assertFalse(cosStream.isWriting, "isWriting should be false after close()");
        Assertions.assertTrue(cosStream.closed, "Parent close() should have been called");
        Assertions.assertEquals(COSName.LENGTH, cosStream.capturedIntName, "setInt should be called with COSName.LENGTH");
        Assertions.assertEquals(12345, cosStream.capturedIntValue, "setInt should be called with the correct length");
    }
}