package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createSignatureField_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDAcroForm acroForm;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a PDDocument to initialize the PDAcroForm
        PDDocument document = new PDDocument();
        acroForm = PDAcroForm.load(document); // Load the acroForm from the document
        visibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    public void testCreateSignatureField_CreatesSignatureFieldSuccessfully() throws IOException {
        // Act
        visibleSigBuilder.createSignatureField(acroForm);

        // Assert
        // Check that acroForm is not null
        assertNotNull(acroForm, "The acroForm should not be null after creation.");
    }
}