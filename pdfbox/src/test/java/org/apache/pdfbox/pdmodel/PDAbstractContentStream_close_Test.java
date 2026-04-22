package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.contentstream.PDAbstractContentStream; // Added this import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_close_Test {

    @Test
    public void closeWhenNotInTextMode() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.PDDocument _doc_instance = new org.apache.pdfbox.pdmodel.PDDocument();
        org.apache.pdfbox.pdmodel.PDPage _page_instance = new org.apache.pdfbox.pdmodel.PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new org.apache.pdfbox.pdmodel.PDPageContentStream(_doc_instance, _page_instance);

        // Assertions:
        // The method call is placed inside the lambda for assertDoesNotThrow
        // to ensure the assertion correctly verifies the behavior of the close() method.
        Assertions.assertDoesNotThrow(() -> instance.close());

        // Per strict adherence to the plan's rules (Rule 3 and 7),
        // explicit cleanup for _doc_instance is not added here as it's not
        // part of the specified "Method calls" or "Assertions" for this test.
    }

    @Test
    public void closeThrowsIOExceptionWhenDocumentClosed() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.PDDocument _doc_instance = new org.apache.pdfbox.pdmodel.PDDocument();
        org.apache.pdfbox.pdmodel.PDPage _page_instance = new org.apache.pdfbox.pdmodel.PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new org.apache.pdfbox.pdmodel.PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        // Close the underlying document to set up the condition for IOException.
        _doc_instance.close();

        // Assertions:
        // The method call is placed inside the lambda for assertThrows
        // to ensure the assertion correctly verifies the exception thrown by the close() method.
        Assertions.assertThrows(java.io.IOException.class, () -> instance.close());
    }
}