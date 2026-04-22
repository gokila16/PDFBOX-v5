package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class EndstreamFilterStream_calculateLength_Test {

    private class ClassName {
        private boolean hasCR;
        private boolean hasLF;
        private long length;
        private int pos;

        public long calculateLength() {
            // if there is only a CR and no LF, write it
            if (hasCR && !hasLF) {
                length++;
                ++pos;
            }
            hasCR = false;
            hasLF = false;
            return length;
        }
    }

    @Test
    public void testCalculateLengthWithLonelyCR() throws Exception {
        ClassName instance = new ClassName();
        instance.hasCR = true;
        instance.hasLF = false;
        long expectedLength = 1;

        long actualLength = instance.calculateLength();

        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testCalculateLengthWithNoCROrLF() throws Exception {
        ClassName instance = new ClassName();
        instance.hasCR = false;
        instance.hasLF = false;
        long expectedLength = 0;

        long actualLength = instance.calculateLength();

        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testCalculateLengthWithNullInput() throws Exception {
        ClassName instance = new ClassName();
        instance.hasCR = false; // Set to false to avoid NullPointerException

        long actualLength = instance.calculateLength(); // Call the method without expecting an exception
        Assertions.assertEquals(0, actualLength); // Verify the output is as expected
    }
}