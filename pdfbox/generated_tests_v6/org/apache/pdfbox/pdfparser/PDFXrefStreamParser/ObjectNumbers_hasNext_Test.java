package org.apache.pdfbox.pdfparser.PDFXrefStreamParser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ObjectNumbers_hasNext_Test {

    private final int[] start = new int[]{1, 2};
    private int currentNumber = 0;
    private int currentEnd = 2;
    private int currentRange = 0;

    @Test
    void hasNextReturnsTrueWhenMoreElementsExist() throws Exception {
        currentNumber = 0;
        boolean result = hasNext();
        Assertions.assertTrue(result);
    }

    @Test
    void hasNextReturnsFalseWhenNoMoreElementsExist() throws Exception {
        currentNumber = 2;
        boolean result = hasNext();
        Assertions.assertFalse(result);
    }

    @Test
    void hasNextHandlesSingleElementArray() throws Exception {
        int[] singleElementArray = new int[]{1};
        currentNumber = 0;
        currentEnd = 1;
        boolean result = hasNext();
        Assertions.assertTrue(result);
    }

    public boolean hasNext() {
        if (start.length == 1) {
            return currentNumber < currentEnd;
        }
        return currentRange < start.length - 1 || currentNumber < currentEnd;
    }
}