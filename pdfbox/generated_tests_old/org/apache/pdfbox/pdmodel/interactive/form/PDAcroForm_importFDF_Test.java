package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.FDFDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDAcroForm_importFDF_Test {

    private PDAcroForm acroForm;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument and then create a PDAcroForm from it
        PDDocument document = new PDDocument();
        acroForm = new PDAcroForm(document);
    }

    @Test
    void testImportFDF_NullDocument_DoesNotThrow() throws IOException {
        // Act & Assert
        assertDoesNotThrow(() -> acroForm.importFDF(null));
    }
}