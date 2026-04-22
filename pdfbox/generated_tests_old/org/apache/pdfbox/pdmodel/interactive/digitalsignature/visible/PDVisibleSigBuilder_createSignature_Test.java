package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createSignature_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private MockPDSignatureField pdSignatureField; // Using a mock class
    private PDPage pdPage;

    @BeforeEach
    public void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        pdSignatureField = new MockPDSignatureField(); // Initialize mock
        pdPage = new PDPage();
    }

    @Test
    public void testCreateSignature_WithValidInputs_SetsSignatureAndWidget() throws IOException {
        // Arrange
        String signerName = "John Doe";

        // Act
        visibleSigBuilder.createSignature(pdSignatureField, pdPage, signerName);

        // Assert
        assertNotNull(pdSignatureField.getValue(), "PDSignature should not be null after creation");
    }

    // Mock class for PDSignatureField
    private static class MockPDSignatureField extends PDSignatureField {
        private String value;

        public MockPDSignatureField() {
            super(null); // Call the superclass constructor with a null document
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public void setValue(String value) {
            this.value = value;
        }

        @Override
        public String getValue() {
            return value;
        }
    }
}