package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_drawForm_Test {

    @Test
    public void drawFormThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDStream pdStream = new PDStream(_doc_instance); // Create a valid PDStream
        PDFormXObject form = new PDFormXObject(pdStream); // Pass the valid PDStream
        instance.beginText();

        // Assertions:
        assertThrows(IllegalStateException.class, () -> instance.drawForm(form));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    public void drawFormSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDStream pdStream = new PDStream(_doc_instance); // Create a valid PDStream
        PDFormXObject form = new PDFormXObject(pdStream); // Pass the valid PDStream
        // inTextMode is false by default for PDPageContentStream

        // Assertions:
        assertDoesNotThrow(() -> instance.drawForm(form));

        // Cleanup
        _doc_instance.close();
    }
}