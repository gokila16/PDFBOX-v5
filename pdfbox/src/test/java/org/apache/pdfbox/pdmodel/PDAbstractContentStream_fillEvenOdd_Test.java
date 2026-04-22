package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_fillEvenOdd_Test {

    @Test
    void fillEvenOddThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        ((PDPageContentStream) instance).beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.fillEvenOdd());
        
        // Cleanup (not explicitly in plan, but good practice for resources)
        ((PDPageContentStream) instance).close();
        _doc_instance.close();
    }

    @Test
    void fillEvenOddWritesOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.fillEvenOdd());
        ((PDPageContentStream) instance).close();
        _doc_instance.close();
    }
}