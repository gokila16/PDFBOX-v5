package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

class Splitter_setStartPage_Test {

    @Test
    void setStartPageThrowsForZero() throws Exception {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStartPage(0));
    }

    @Test
    void setStartPageThrowsForNegative() throws Exception {
        Splitter instance = new Splitter();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStartPage(-1));
    }

    @Test
    void setStartPageSuccessfullySetsOne() throws Exception {
        Splitter instance = new Splitter();
        instance.setStartPage(1);
        Assertions.assertEquals(1, instance.getStartPage());
    }

    @Test
    void setStartPageSuccessfullySetsPositiveValue() throws Exception {
        Splitter instance = new Splitter();
        instance.setStartPage(5);
        Assertions.assertEquals(5, instance.getStartPage());
    }
}