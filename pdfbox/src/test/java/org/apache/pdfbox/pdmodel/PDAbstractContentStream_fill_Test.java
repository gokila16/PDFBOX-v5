package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_fill_Test {

    @Test
    void fillThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);

            instance.beginText();
            IllegalStateException exception = assertThrows(IllegalStateException.class, () -> instance.fill());
            assertEquals("Error: fill is not allowed within a text block.", exception.getMessage());
        } finally {
            if (instance != null) {
                instance.close();
            }
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }

    @Test
    void fillSuccessfullyWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            // A newly created PDPageContentStream is expected to have inTextMode = false by default.

            assertDoesNotThrow(() -> instance.fill());
            // No specific output assertion is possible due to construction constraints.
            // The absence of an exception implies successful execution.
        } finally {
            if (instance != null) {
                instance.close();
            }
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }
}