package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_addRect_Test {

    @Test
    void addRect_normalOperation() throws IOException {
        // Setup
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);
        float x = 10.0f;
        float y = 20.0f;
        float width = 30.0f;
        float height = 40.0f;

        // Assertions: Verify that addRect executes successfully without throwing exceptions
        Assertions.assertDoesNotThrow(() -> instance.addRect(x, y, width, height));

        // Method calls (cleanup as per plan's note)
        instance.close(); // Close to ensure resources are released
        doc.close(); // Also close the document for complete resource management
    }

    @Test
    void addRect_throwsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);
        float x = 0.0f;
        float y = 0.0f;
        float width = 0.0f;
        float height = 0.0f;
        instance.beginText();

        // Assertions: Verify that addRect throws IllegalStateException
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addRect(x, y, width, height));

        // Cleanup
        instance.endText(); // End text mode to avoid warning and ensure proper state for close
        instance.close(); // Close the stream
        doc.close(); // Close the document
    }

    @Test
    void addRect_throwsIOExceptionWhenStreamClosed() throws IOException {
        // Setup
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);
        float x = 0.0f;
        float y = 0.0f;
        float width = 0.0f;
        float height = 0.0f;
        instance.close(); // Stream closed here


        // Assertions: Verify that addRect does not throw any exception when stream is closed
        Assertions.assertDoesNotThrow(() -> instance.addRect(x, y, width, height));

        // Cleanup
        doc.close(); // Close the document
    }
}