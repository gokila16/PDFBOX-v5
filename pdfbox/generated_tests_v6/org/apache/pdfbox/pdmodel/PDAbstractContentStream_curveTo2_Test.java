package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_curveTo2_Test {

    @Test
    public void happyPathCurveTo2() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.curveTo2(0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Test
    public void illegalStateExceptionInTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set instance to text mode
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo2(0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Test
    public void ioExceptionOnWrite() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a write failure
        Assertions.assertThrows(IOException.class, () -> instance.curveTo2(0.0f, 0.0f, 0.0f, 0.0f));
    }
}