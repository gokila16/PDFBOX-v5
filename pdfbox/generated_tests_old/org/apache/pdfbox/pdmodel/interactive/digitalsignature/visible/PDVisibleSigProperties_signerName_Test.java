package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigProperties_signerName_Test {

    @Test
    public void testSignerNameSetsCorrectly() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        String expectedSignerName = "John Doe";

        // Act
        PDVisibleSigProperties result = visibleSigProperties.signerName(expectedSignerName);

        // Assert
        assertEquals(expectedSignerName, result.getSignerName(), "The signer name should be set correctly.");
    }
}