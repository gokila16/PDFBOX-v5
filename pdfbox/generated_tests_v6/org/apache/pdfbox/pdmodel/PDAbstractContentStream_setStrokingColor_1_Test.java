package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_setStrokingColor_1_Test {

    @Test
    void happyPathSetStrokingColor() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(0.5f, 0.5f, 0.5f));
    }

    @Test
    void edgeCaseSetStrokingColor() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(0.0f, 1.0f, 0.0f));
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(1.0f, 0.0f, 1.0f));
    }

    @Test
    void invalidParameterSetStrokingColor() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(-0.1f, 0.5f, 0.5f));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(0.5f, 1.1f, 0.5f));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(0.5f, 0.5f, -0.1f));
    }
}