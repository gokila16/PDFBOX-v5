package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_setNonStrokingColor_2_Test {

    @Test
    void testSetNonStrokingColorHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(c, m, y, k));
    }

    @Test
    void testSetNonStrokingColorEdgeCase() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 1.0f;
        float m = 1.0f;
        float y = 1.0f;
        float k = 1.0f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(c, m, y, k));
    }

    @Test
    void testSetNonStrokingColorThrowsException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f; // Invalid input
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
    }
}