package org.apache.pdfbox.pdmodel;

import java.lang.IllegalArgumentException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PageMode_fromString_Test {

    @Test
    public void validPageModeTest() throws Exception {
        PageMode result = PageMode.fromString("USE_NONE");
        Assertions.assertEquals(PageMode.USE_NONE, result);
    }

    @Test
    public void invalidPageModeTest() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageMode.fromString("INVALID_MODE"));
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageMode.fromString((String) null));
    }
}