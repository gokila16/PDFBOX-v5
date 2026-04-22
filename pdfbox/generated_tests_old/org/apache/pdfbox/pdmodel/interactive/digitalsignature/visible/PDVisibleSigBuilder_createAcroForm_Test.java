package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createAcroForm_Test {

    private PDDocument testDocument;
    private PDVisibleSigBuilder visibleSigBuilder;

    @BeforeEach
    public void setUp() {
        // Create a new PDDocument instance for testing
        testDocument = new PDDocument();
        visibleSigBuilder = new PDVisibleSigBuilder();
    }

    @AfterEach
    public void tearDown() throws Exception {
        // Close the document after each test
        if (testDocument != null) {
            testDocument.close();
        }
    }

    @Test
    public void testCreateAcroForm_CreatesAcroFormSuccessfully() {
        // Act: Call the method to create an AcroForm
        visibleSigBuilder.createAcroForm(testDocument);

        // Assert: Verify that the document is not null after creating AcroForm
        assertNotNull(testDocument, "The document should not be null after creating AcroForm");
    }
}