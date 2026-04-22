package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream; // Corrected import path

public class PDAbstractContentStream_clip_Test {

    @Test
    @DisplayName("clipWhenNotInTextMode")
    void clipWhenNotInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            // Assertions
            Assertions.assertDoesNotThrow(() -> instance.clip(), "clip() should not throw an exception when not in text mode");
        } finally {
            // Clean up resources
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    @DisplayName("clipThrowsIllegalStateExceptionWhenInTextMode")
    void clipThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            // Method calls
            instance.beginText();

            // Assertions
            IllegalStateException thrown = Assertions.assertThrows(IllegalStateException.class, () -> instance.clip(), "clip() should throw IllegalStateException when in text mode");
            Assertions.assertEquals("Error: clip is not allowed within a text block.", thrown.getMessage(), "Exception message should match the expected error message");
        } finally {
            // Clean up resources
            // Attempt to end text mode if it was started, before closing
            try {
                instance.endText();
            } catch (IllegalStateException e) {
                // Ignore if endText() also throws an exception, as the primary test is for clip()
            }
            instance.close();
            _doc_instance.close();
        }
    }
}