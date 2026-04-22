package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

// Constraint 1: Class name MUST be exactly: PDAbstractContentStream_drawImage_0_Test
public class PDAbstractContentStream_drawImage_0_Test {

    @Test
    public void drawImageThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The original error was "IllegalArgumentException: Image type UNKNOWN not supported" because new byte[0] is not a valid image.
        // Fix: Provide a minimal valid PNG image byte array. This 1x1 black PNG is recognized by PDFBox.
        // The byte array was previously interpreted as 69 separate arguments.
        byte[] imageData = new byte[]{
            (byte)0x89, (byte)0x50, (byte)0x4E, (byte)0x47, (byte)0x0D, (byte)0x0A, (byte)0x1A, (byte)0x0A,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x0D, (byte)0x49, (byte)0x48, (byte)0x44, (byte)0x52,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x01, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x01,
            (byte)0x08, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x3A, (byte)0x7F, (byte)0x9B,
            (byte)0xC0, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x0C, (byte)0x49, (byte)0x44, (byte)0x41,
            (byte)0x54, (byte)0x78, (byte)0xDA, (byte)0xED, (byte)0xC1, (byte)0x01, (byte)0x01, (byte)0x00,
            (byte)0x00, (byte)0x00, (byte)0xC2, (byte)0xA0, (byte)0xF7, (byte)0x4F, (byte)0x6D, (byte)0x00,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x49, (byte)0x45, (byte)0x4E, (byte)0x44, (byte)0xAE,
            (byte)0x42, (byte)0x60, (byte)0x82
        };
        PDImageXObject image = PDImageXObject.createFromByteArray(_doc_instance, imageData, "testImage");
        float x = 0.0f;
        float y = 0.0f;
        float width = 100.0f;
        float height = 100.0f;

        try {
            // Method calls:
            instance.beginText();
            Assertions.assertThrows(IllegalStateException.class, () -> instance.drawImage(image, x, y, width, height));
            // Assertions:
            // assertThrows(IllegalStateException.class) verifies that the expected exception is thrown.
        } finally {
            _doc_instance.close();
        }
    }

    @Test
    public void drawImageSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The original error was "IllegalArgumentException: Image type UNKNOWN not supported" because new byte[0] is not a valid image.
        // Fix: Provide a minimal valid PNG image byte array. This 1x1 black PNG is recognized by PDFBox.
        // The byte array was previously interpreted as 69 separate arguments.
        byte[] imageData = new byte[]{
            (byte)0x89, (byte)0x50, (byte)0x4E, (byte)0x47, (byte)0x0D, (byte)0x0A, (byte)0x1A, (byte)0x0A,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x0D, (byte)0x49, (byte)0x48, (byte)0x44, (byte)0x52,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x01, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x01,
            (byte)0x08, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x3A, (byte)0x7F, (byte)0x9B,
            (byte)0xC0, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x0C, (byte)0x49, (byte)0x44, (byte)0x41,
            (byte)0x54, (byte)0x78, (byte)0xDA, (byte)0xED, (byte)0xC1, (byte)0x01, (byte)0x01, (byte)0x00,
            (byte)0x00, (byte)0x00, (byte)0xC2, (byte)0xA0, (byte)0xF7, (byte)0x4F, (byte)0x6D, (byte)0x00,
            (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x49, (byte)0x45, (byte)0x4E, (byte)0x44, (byte)0xAE,
            (byte)0x42, (byte)0x60, (byte)0x82
        };
        PDImageXObject image = PDImageXObject.createFromByteArray(_doc_instance, imageData, "testImage");
        float x = 0.0f;
        float y = 0.0f;
        float width = 100.0f;
        float height = 100.0f;

        try {
            // Method calls:
            Assertions.assertDoesNotThrow(() -> instance.drawImage(image, x, y, width, height));
            // Assertions:
            // assertDoesNotThrow() verifies that no exception is thrown during the execution.
        } finally {
            _doc_instance.close();
        }
    }
}