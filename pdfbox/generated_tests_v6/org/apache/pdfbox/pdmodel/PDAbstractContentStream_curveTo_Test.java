package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_curveTo_Test {

    @Test
    public void happyPath_curveTo() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 0.0f;
        float y1 = 0.0f;
        float x2 = 1.0f;
        float y2 = 1.0f;
        float x3 = 2.0f;
        float y3 = 2.0f;
        Assertions.assertDoesNotThrow(() -> instance.curveTo(x1, y1, x2, y2, x3, y3));
    }

    @Test
    public void exceptionThrown_inTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo(0.0f, 0.0f, 1.0f, 1.0f, 2.0f, 2.0f));
    }

    @Test
    public void exceptionThrown_ioException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream
        Assertions.assertThrows(IOException.class, () -> instance.curveTo(0.0f, 0.0f, 1.0f, 1.0f, 2.0f, 2.0f));
    }
}