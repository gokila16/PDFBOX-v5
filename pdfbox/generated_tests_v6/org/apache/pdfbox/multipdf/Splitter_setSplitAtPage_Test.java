package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Splitter {
    public int splitLength;

    public void setSplitAtPage(int split) {
        if (split <= 0) {
            throw new IllegalArgumentException("Number of pages is smaller than one");
        }
        splitLength = split;
    }
}

public class Splitter_setSplitAtPage_Test {

    @Test
    public void testSetSplitAtPageHappyPath() throws Exception {
        Splitter splitter = new Splitter();
        splitter.setSplitAtPage(5);
        assertEquals(5, splitter.splitLength);
    }

    @Test
    public void testSetSplitAtPageEdgeCase() throws Exception {
        Splitter splitter = new Splitter();
        splitter.setSplitAtPage(1);
        assertEquals(1, splitter.splitLength);
    }

    @Test
    public void testSetSplitAtPageThrowsException() throws Exception {
        Splitter splitter = new Splitter();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> splitter.setSplitAtPage(0));
        assertEquals("Number of pages is smaller than one", exception.getMessage());
    }
}