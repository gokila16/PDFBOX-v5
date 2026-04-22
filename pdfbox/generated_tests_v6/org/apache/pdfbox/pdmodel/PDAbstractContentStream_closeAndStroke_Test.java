package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.operator.OperatorName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_closeAndStroke_Test {

    @Test
    void closeAndStroke_happyPath() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.closeAndStroke());
    }

    @Test
    void closeAndStroke_illegalStateExceptionInTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true (not provided in the construction statements).
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndStroke());
    }

    @Test
    void closeAndStroke_ioExceptionOnWrite() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the output stream (not provided in the construction statements).
        Assertions.assertThrows(IOException.class, () -> instance.closeAndStroke());
    }
}