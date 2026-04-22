package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_setStrokingColor_2_Test {

    @Test
    void testSetStrokingColorHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(c, m, y, k));
    }

    @Test
    void testSetStrokingColorInvalidParameters() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f; // Invalid value
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
    }

    @Test
    void testSetStrokingColorEdgeCase() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.0f; // Lower boundary
        float m = 1.0f; // Upper boundary
        float y = 0.0f; // Lower boundary
        float k = 1.0f; // Upper boundary
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(c, m, y, k));
    }
}