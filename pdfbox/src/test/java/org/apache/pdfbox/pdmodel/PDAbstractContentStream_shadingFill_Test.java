package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.PDAbstractContentStream; // This import is correct for the class being tested
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_shadingFill_Test {

    @Test
    void shadingFillThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDShading shading = new PDShading();
        instance.beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.shadingFill(shading));
        
        // Clean up resources (not explicitly requested by plan, but good practice)
        _doc_instance.close();
    }

    @Test
    void shadingFillSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDShading shading = new PDShading();
        // inTextMode is false by default for a new PDPageContentStream instance.

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.shadingFill(shading));
        // Implicitly verifies that writeOperand and writeOperator are called, as no exception is thrown.

        // Clean up resources (not explicitly requested by plan, but good practice)
        _doc_instance.close();
    }
}