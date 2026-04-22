package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_visualSignEnabled_Test {

    @Test
    public void testVisualSignEnabledTrue() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        
        // Act
        PDVisibleSigProperties result = visibleSigProperties.visualSignEnabled(true);
        
        // Assert
        assertEquals(true, result.isVisualSignEnabled(), "The visual sign should be enabled.");
    }

    @Test
    public void testVisualSignEnabledFalse() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        
        // Act
        PDVisibleSigProperties result = visibleSigProperties.visualSignEnabled(false);
        
        // Assert
        assertEquals(false, result.isVisualSignEnabled(), "The visual sign should not be enabled.");
    }
}