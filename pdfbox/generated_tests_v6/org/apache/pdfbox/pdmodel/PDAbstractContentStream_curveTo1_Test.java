package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_curveTo1_Test {

    @Test
    public void curveTo1_happyPath() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 0.0f;
        float y1 = 0.0f;
        float x3 = 1.0f;
        float y3 = 1.0f;
        Assertions.assertDoesNotThrow(() -> instance.curveTo1(x1, y1, x3, y3));
    }

    @Test
    public void curveTo1_illegalStateExceptionInTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true
        float x1 = 0.0f;
        float y1 = 0.0f;
        float x3 = 1.0f;
        float y3 = 1.0f;
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo1(x1, y1, x3, y3));
    }

    @Test
    public void curveTo1_ioException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream
        float x1 = 0.0f;
        float y1 = 0.0f;
        float x3 = 1.0f;
        float y3 = 1.0f;
        Assertions.assertThrows(IOException.class, () -> instance.curveTo1(x1, y1, x3, y3));
    }
}