package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_moveTo_Test {

    @Test
    public void moveToValidCoordinates() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.moveTo(0.0f, 0.0f));
    }

    @Test
    public void moveToInTextBlock() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true
        Assertions.assertThrows(IllegalStateException.class, () -> instance.moveTo(0.0f, 0.0f));
    }

    @Test
    public void moveToIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream
        Assertions.assertThrows(IOException.class, () -> instance.moveTo(0.0f, 0.0f));
    }
}