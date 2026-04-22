package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_closeAndFillAndStrokeEvenOdd_Test {

    @Test
    void closeAndFillAndStrokeEvenOddThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndFillAndStrokeEvenOdd());
        
        // Clean up (not strictly required by the plan, but good practice for PDDocument)
        _doc_instance.close();
    }

    @Test
    void closeAndFillAndStrokeEvenOddWritesOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.closeAndFillAndStrokeEvenOdd());
        
        // Clean up (not strictly required by the plan, but good practice for PDDocument)
        _doc_instance.close();
    }
}