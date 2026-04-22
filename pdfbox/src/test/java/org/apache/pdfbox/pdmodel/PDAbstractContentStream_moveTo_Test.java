package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PDAbstractContentStream_moveTo_Test {

    // Adding an explicit public no-argument constructor to ensure test class discoverability
    // by JUnit Platform, which sometimes helps resolve "No tests matching pattern" errors
    // when the environment is sensitive to implicit constructors.
    public PDAbstractContentStream_moveTo_Test() {
        // Default constructor
    }

    @Test
    public void moveToThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 0.0f;
        float y = 0.0f;

        // Method calls
        instance.beginText();

        // Assertions
        assertThrows(IllegalStateException.class, () -> instance.moveTo(x, y));
        
        // Clean up (not explicitly in plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void moveToSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 0.0f;
        float y = 0.0f;

        // Method calls (moveTo is inside assertDoesNotThrow)

        // Assertions
        assertDoesNotThrow(() -> instance.moveTo(x, y));

        // Clean up (not explicitly in plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }
}