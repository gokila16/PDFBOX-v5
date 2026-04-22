package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_clipEvenOdd_Test {

    @Test
    void clipEvenOddThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.clipEvenOdd());
        instance.endText();
        instance.close();
        _doc_instance.close(); // Ensure document is closed to prevent resource leaks
    }

    @Test
    void clipEvenOddCompletesSuccessfullyWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.clipEvenOdd());
        instance.close();
        _doc_instance.close(); // Ensure document is closed to prevent resource leaks
    }
}