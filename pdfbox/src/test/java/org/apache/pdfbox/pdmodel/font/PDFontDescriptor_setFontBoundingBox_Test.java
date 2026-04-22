package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;

public class PDFontDescriptor_setFontBoundingBox_Test {

    @Test
    void setFontBoundingBoxWithNullRectangleThrowsNPE() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontBoundingBox(null));
    }

    @Test
    void setFontBoundingBoxWithNonNullRectangleThrowsNPE() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        PDRectangle rect = new PDRectangle();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontBoundingBox(rect));
    }
}