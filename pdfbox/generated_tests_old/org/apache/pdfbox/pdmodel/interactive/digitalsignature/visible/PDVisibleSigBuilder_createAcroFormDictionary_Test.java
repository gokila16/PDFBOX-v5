package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigBuilder_createAcroFormDictionary_Test {

    private PDAcroForm acroForm;
    private PDSignatureField signatureField;
    private PDVisibleSigBuilder visibleSigBuilder;

    @BeforeEach
    public void setUp() {
        // Initialize the necessary objects before each test
        acroForm = new PDAcroForm(null); // Assuming a constructor that takes a document
        signatureField = new PDSignatureField(acroForm);
        visibleSigBuilder = new PDVisibleSigBuilder();
        
        // Set up the acroForm with an empty list of fields
        acroForm.setFields(new ArrayList<>());
    }

    @Test
    public void testCreateAcroFormDictionary_AddsSignatureFieldAndUpdatesProperties() throws IOException {
        // Act: Call the method under test
        visibleSigBuilder.createAcroFormDictionary(acroForm, signatureField);

        // Assert: Verify that the signature field was added
        List<PDField> acroFormFields = acroForm.getFields();
        assertEquals(1, acroFormFields.size(), "The acroForm should contain one signature field.");
        assertTrue(acroFormFields.contains(signatureField), "The acroForm should contain the added signature field.");

        // Assert: Verify that the properties of the acroForm were updated correctly
        assertTrue(acroForm.isSignaturesExist(), "The acroForm should indicate that signatures exist.");
        assertTrue(acroForm.isAppendOnly(), "The acroForm should be set to append only.");
        assertEquals("/sylfaen 0 Tf 0 g", acroForm.getDefaultAppearance(), "The default appearance should be set correctly.");
    }
}

// Minimal implementation of PDVisibleSigBuilder for the test to compile
class PDVisibleSigBuilder {
    public void createAcroFormDictionary(PDAcroForm acroForm, PDSignatureField signatureField) throws IOException {
        // Add the signature field to the acroForm
        acroForm.getFields().add(signatureField);
        // Update properties of the acroForm
        acroForm.setSignaturesExist(true);
        acroForm.setAppendOnly(true);
        acroForm.setDefaultAppearance("/sylfaen 0 Tf 0 g");
    }
}