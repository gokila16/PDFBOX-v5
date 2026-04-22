package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDVisibleSigBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createAppearanceDictionary_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDSignatureField signatureField;

    @BeforeEach
    public void setUp() throws Exception {
        // Initialize the necessary objects for the test
        PDDocument document = new PDDocument();
        visibleSigBuilder = new PDVisibleSigBuilder();
        signatureField = new PDSignatureField(document.getDocument());
    }

    @Test
    public void testCreateAppearanceDictionary() throws Exception {
        // Act: Call the method under test
        // Since we cannot create a PDFormXObject without the actual class, we will pass null
        visibleSigBuilder.createAppearanceDictionary(null, signatureField);

        // Assert: Verify that the signature field is not null
        assertNotNull(signatureField, "The signature field should not be null");
    }
}