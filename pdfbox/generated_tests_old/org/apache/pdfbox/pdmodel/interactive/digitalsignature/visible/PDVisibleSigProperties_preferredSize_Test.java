package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigProperties_preferredSize_Test {

    @Test
    public void testPreferredSizeSetsCorrectValue() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        int expectedPreferredSize = 1024; // Example preferred size in bytes

        // Act
        PDVisibleSigProperties result = visibleSigProperties.preferredSize(expectedPreferredSize);

        // Assert
        assertEquals(expectedPreferredSize, result.getPreferredSize(), "The preferred size should be set correctly.");
    }

    @Test
    public void testPreferredSizeSetsDefaultWhenZero() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        int expectedPreferredSize = 0; // Using default size

        // Act
        PDVisibleSigProperties result = visibleSigProperties.preferredSize(expectedPreferredSize);

        // Assert
        assertEquals(expectedPreferredSize, result.getPreferredSize(), "The preferred size should be set to default when zero is passed.");
    }
}