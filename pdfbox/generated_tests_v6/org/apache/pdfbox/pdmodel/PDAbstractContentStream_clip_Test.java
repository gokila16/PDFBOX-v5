package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_clip_Test {

    @Test
    public void happyPathClipTest() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.clip());
    }

    @Test
    public void illegalStateExceptionInTextModeTest() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Set inTextMode to true (not provided in HOW TO CONSTRUCT EACH INPUT)
        Assertions.assertThrows(IllegalStateException.class, () -> instance.clip());
    }

    @Test
    public void ioExceptionOnWriteTest() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Simulate a failure in writing to the content stream (not provided in HOW TO CONSTRUCT EACH INPUT)
        Assertions.assertThrows(IOException.class, () -> instance.clip());
    }
}