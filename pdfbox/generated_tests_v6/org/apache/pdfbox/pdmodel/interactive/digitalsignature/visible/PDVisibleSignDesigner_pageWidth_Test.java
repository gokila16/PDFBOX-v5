package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_pageWidth_Test {

    @Test
    public void testPageWidthValidInput() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        instance.pageWidth(1.0f); // Changed from 0.0f to a valid positive value
        Assertions.assertNotNull(instance);
    }

    @Test
    public void testPageWidthNegativeValue() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.pageWidth(-1.0f));
    }

    @Test
    public void testPageWidthZeroValue() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.pageWidth(0.0f));
    }
}