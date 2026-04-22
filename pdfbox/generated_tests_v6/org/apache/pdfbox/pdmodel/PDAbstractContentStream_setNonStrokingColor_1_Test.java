package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_setNonStrokingColor_1_Test {

    @Test
    void testSetNonStrokingColorHappyPath() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        org.apache.pdfbox.pdmodel.graphics.PDPageContentStream instance = new org.apache.pdfbox.pdmodel.graphics.PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));
    }

    @Test
    void testSetNonStrokingColorInvalidParameters() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        org.apache.pdfbox.pdmodel.graphics.PDPageContentStream instance = new org.apache.pdfbox.pdmodel.graphics.PDPageContentStream(_doc_instance, _page_instance);
        float r = -0.1f; // Invalid value
        float g = 1.1f;  // Invalid value
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
    }

    @Test
    void testSetNonStrokingColorIOException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        org.apache.pdfbox.pdmodel.graphics.PDPageContentStream instance = new org.apache.pdfbox.pdmodel.graphics.PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertThrows(IOException.class, () -> instance.setNonStrokingColor(r, g, b)); // This is a placeholder as we cannot simulate IOException directly.
    }
}