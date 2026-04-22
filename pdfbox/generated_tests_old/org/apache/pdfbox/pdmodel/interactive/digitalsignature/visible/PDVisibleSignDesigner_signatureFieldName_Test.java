package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class PDVisibleSignDesigner_signatureFieldName_Test {

    @Test
    public void testSignatureFieldNameSetsCorrectValue() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Create a new PDDocument
        InputStream inputStream = new ByteArrayInputStream(new byte[0]); // Create an empty InputStream
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner(document, inputStream, 0);
        String expectedSignatureFieldName = "TestSignatureField";

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.signatureFieldName(expectedSignatureFieldName);

        // Assert
        assertEquals(expectedSignatureFieldName, result.getSignatureFieldName(), 
                     "The signature field name should be set correctly.");

        // Clean up
        document.close(); // Close the document to avoid resource leaks
    }
}