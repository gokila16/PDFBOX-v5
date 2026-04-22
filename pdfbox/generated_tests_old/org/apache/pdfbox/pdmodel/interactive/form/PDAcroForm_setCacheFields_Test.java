package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDAcroForm_setCacheFields_Test {

    private PDAcroForm pdfAcroForm;

    @BeforeEach
    void setUp() {
        // Create a PDDocument instance to pass to the PDAcroForm constructor
        PDDocument document = new PDDocument();
        pdfAcroForm = new PDAcroForm(document);
    }

    @Test
    void testSetCacheFields() {
        // Simply test that we can set cache fields without errors
        pdfAcroForm.setCacheFields(true);
        assertNotNull(pdfAcroForm, "PDAcroForm should be initialized.");
    }
}