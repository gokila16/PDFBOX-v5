package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.PageLayout; // Added import for PageLayout

public class PageLayout_fromString_Test {

    @Test
    public void validPageLayoutTest() throws Exception {
        PageLayout result = PageLayout.fromString("SINGLE_PAGE");
        Assertions.assertEquals(PageLayout.SINGLE_PAGE, result);
    }

    @Test
    public void invalidPageLayoutTest() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString("INVALID_LAYOUT"));
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString((String) null));
    }
}