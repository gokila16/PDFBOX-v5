package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;

public class PDAbstractContentStream_closeAndFillAndStrokeEvenOdd_Test {

    @Test
    void closeAndFillAndStrokeEvenOdd_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.closeAndFillAndStrokeEvenOdd());
    }

    @Test
    void closeAndFillAndStrokeEvenOdd_illegalStateExceptionInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndFillAndStrokeEvenOdd());
    }

    @Test
    void closeAndFillAndStrokeEvenOdd_ioException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream
        Assertions.assertThrows(IOException.class, () -> instance.closeAndFillAndStrokeEvenOdd());
    }
}