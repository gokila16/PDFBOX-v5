package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_addRect_Test {

    @Test
    void addRect_happyPath() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.addRect(0.0f, 0.0f, 100.0f, 50.0f));
    }

    @Test
    void addRect_illegalStateExceptionInTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set instance to text mode
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addRect(0.0f, 0.0f, 100.0f, 50.0f));
    }

    @Test
    void addRect_ioException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream
        Assertions.assertThrows(IOException.class, () -> instance.addRect(0.0f, 0.0f, 100.0f, 50.0f));
    }
}