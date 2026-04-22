package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setFontBoundingBox_Test {

    @Test
    void setFontBoundingBox_withNonNullRectangle() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dictionary);
        PDRectangle rect = new PDRectangle();

        // Method calls:
        instance.setFontBoundingBox(rect);
        PDRectangle actualRect = instance.getFontBoundingBox();

        // Assertions:
        Assertions.assertEquals(rect, actualRect);
    }

    @Test
    void setFontBoundingBox_withNullRectangle() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dictionary);
        PDRectangle rect = null;

        // Method calls:
        instance.setFontBoundingBox(rect);
        PDRectangle actualRect = instance.getFontBoundingBox();

        // Assertions:
        Assertions.assertNull(actualRect);
    }
}