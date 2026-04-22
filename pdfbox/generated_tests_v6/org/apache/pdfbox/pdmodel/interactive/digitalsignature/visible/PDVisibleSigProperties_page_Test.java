package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_page_Test {

    @Test
    public void testPageValidInput() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int page = 1;
        PDVisibleSigProperties result = instance.page(page);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void testPageZero() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int page = 0;
        PDVisibleSigProperties result = instance.page(page);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void testPageNegative() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int page = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.page(page));
    }
}