package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.multipdf.Splitter;
import java.lang.IllegalArgumentException;

public class Splitter_setSplitAtPage_Test {

    @Test
    public void setSplitAtPageThrowsExceptionForZeroOrLess() throws Exception {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setSplitAtPage(0));
    }

    @Test
    public void setSplitAtPageAcceptsPositiveValue() throws Exception {
        Splitter instance = new Splitter();
        Assertions.assertDoesNotThrow(() -> instance.setSplitAtPage(1));
    }
}