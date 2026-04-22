package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDAbstractContentStream_drawForm_Test {

    @Test
    public void drawFormThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFormXObject form = new PDFormXObject(_doc_instance);
        // Assumption: PDPageContentStream has a public method beginText() that sets inTextMode to true.
        // This method is standard for PDF content streams but not explicitly listed in the provided API.
        // If not available, this branch cannot be tested under the given constraints.
        ((PDPageContentStream) instance).beginText();

        // Method calls:
        // The call is wrapped in a lambda for assertThrows
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawForm(form));
        
        _doc_instance.close();
    }

    @Test
    public void drawFormSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFormXObject form = new PDFormXObject(_doc_instance);
        // A newly created PDPageContentStream instance is not in text mode by default.
        // No explicit action is needed to ensure inTextMode is false.

        // Method calls:
        // The call is wrapped in a lambda for assertDoesNotThrow
        Assertions.assertDoesNotThrow(() -> instance.drawForm(form));
        
        _doc_instance.close();
    }
}