package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigProperties_signatureReason_Test {

    @Test
    public void testSignatureReasonSetsCorrectValue() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        String expectedSignatureReason = "Document approved by John Doe";

        // Act
        visibleSigProperties.signatureReason(expectedSignatureReason);

        // Assert
        assertEquals(expectedSignatureReason, visibleSigProperties.getSignatureReason(), 
                     "The signature reason should be set correctly.");
    }
}