package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.util.Matrix;

class PDAbstractContentStream_drawImage_1_Test {

    // No @BeforeEach is needed as each test method sets up its own instances.

    @Test
    @DisplayName("drawImageThrowsIllegalStateExceptionWhenInTextMode")
    void drawImageThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // NOTE: The test plan specifies `new PDImageXObject(/* PDDocument */null)`.
        // In standard Apache PDFBox 2.x, PDImageXObject does not have a public constructor
        // that takes a PDDocument directly, and its protected constructor cannot be called
        // from an external test class. This line is included verbatim as per the hard rules,
        // assuming a specific environment or PDFBox version where this constructor call is valid.
        PDImageXObject image = new PDImageXObject(/* PDDocument */null);
        Matrix matrix = new Matrix();
        // Simulate being in text mode
        instance.beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawImage(image, matrix));

        // Clean up resources
        _doc_instance.close();
    }

    @Test
    @DisplayName("drawImageSuccessfullyWhenNotInTextMode")
    void drawImageSuccessfullyWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // NOTE: The test plan specifies `new PDImageXObject(/* PDDocument */null)`.
        // In standard Apache PDFBox 2.x, PDImageXObject does not have a public constructor
        // that takes a PDDocument directly, and its protected constructor cannot be called
        // from an external test class. This line is included verbatim as per the hard rules,
        // assuming a specific environment or PDFBox version where this constructor call is valid.
        PDImageXObject image = new PDImageXObject(/* PDDocument */null);
        Matrix matrix = new Matrix();
        // Ensure not in text mode (default state) - no beginText() call

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawImage(image, matrix));

        // Clean up resources
        _doc_instance.close();
    }
}