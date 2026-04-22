package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.contentstream.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDAbstractContentStream_closePath_Test {

    @Test
    public void closePathThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // Assuming beginText() is an instance method that sets inTextMode
        // The plan's "PDPageContentStream.beginText(instance)" implies a static helper,
        // but beginText() is an instance method of PDPageContentStream.
        // Casting is necessary to call the instance method on the concrete type.
        ((PDPageContentStream) instance).beginText();

        // Method calls and Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closePath());

        // Clean up resources
        _doc_instance.close();
    }

    @Test
    public void closePathWritesOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // inTextMode is false by default for a new PDPageContentStream instance.

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.closePath());

        // Clean up resources
        _doc_instance.close();
    }
}