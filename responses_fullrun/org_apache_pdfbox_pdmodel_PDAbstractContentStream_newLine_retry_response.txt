package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream; // Corrected import
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_newLine_Test {

    @Test
    public void newLineThrowsIllegalStateExceptionWhenNotInTextMode() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        Assertions.assertThrows(IllegalStateException.class, () -> instance.newLine());
    }

    @Test
    public void newLineDoesNotThrowExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.beginText();
        Assertions.assertDoesNotThrow(() -> instance.newLine());
        // Clean up resources
        instance.endText(); // Added for proper cleanup, though not explicitly in plan
        instance.close(); // Added for proper cleanup, though not explicitly in plan
        _doc_instance.close(); // Added for proper cleanup, though not explicitly in plan
    }
}