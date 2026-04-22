package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigProperties_signerLocation_Test {

    @Test
    public void testSignerLocationSetsCorrectValue() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        String expectedSignerLocation = "New York, USA";

        // Act
        PDVisibleSigProperties result = visibleSigProperties.signerLocation(expectedSignerLocation);

        // Assert
        assertEquals(expectedSignerLocation, result.getSignerLocation(), "The signer location should be set correctly.");
    }
}