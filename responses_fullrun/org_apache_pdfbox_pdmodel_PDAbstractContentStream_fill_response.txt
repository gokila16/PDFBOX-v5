package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_fill_Test {

    @Test
    @DisplayName("fillSuccessfully: Verify that fill() executes successfully without throwing an exception when not in text mode.")
    void fillSuccessfully() throws IOException {
        // Setup
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);

        // Assertions
        // The instance.fill() call is performed within the assertDoesNotThrow lambda.
        Assertions.assertDoesNotThrow(() -> instance.fill());

        // Method calls (cleanup)
        instance.close();
        doc.close();
    }

    @Test
    @DisplayName("fillThrowsIllegalStateExceptionInTextMode: Verify that fill() throws an IllegalStateException when called within a text block.")
    void fillThrowsIllegalStateExceptionInTextMode() throws IOException {
        // Setup
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);

        // Method calls (setup for assertion)
        instance.beginText();

        // Assertions
        Assertions.assertThrows(IllegalStateException.class, () -> instance.fill());

        // Method calls (cleanup)
        instance.endText(); // Clean up text mode
        instance.close();
        doc.close();
    }
}