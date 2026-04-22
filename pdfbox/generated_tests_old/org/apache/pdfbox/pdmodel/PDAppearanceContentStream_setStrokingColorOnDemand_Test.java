package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceContentStream;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDAppearanceContentStream_setStrokingColorOnDemand_Test {

    @Test
    void testSetStrokingColorOnDemand_WithValidColor_ShouldReturnTrue() throws IOException {
        // Arrange
        PDColor validColor = new PDColor(new float[]{0.5f, 0.5f, 0.5f}, PDColor.COLORSPACE_RGB); // Use a valid color space
        PDAppearanceStream appearanceStream = new PDAppearanceStream(new COSStream()); // Create a valid appearance stream
        PDAppearanceContentStream contentStream = new PDAppearanceContentStream(appearanceStream); // Use the constructor with an argument

        // Act
        boolean result = contentStream.setStrokingColorOnDemand(validColor);

        // Assert
        assertTrue(result, "Expected setStrokingColorOnDemand to return true for a valid color.");
    }

    @Test
    void testSetStrokingColorOnDemand_WithNullColor_ShouldReturnFalse() throws IOException {
        // Arrange
        PDColor nullColor = null;
        PDAppearanceStream appearanceStream = new PDAppearanceStream(new COSStream()); // Create a valid appearance stream
        PDAppearanceContentStream contentStream = new PDAppearanceContentStream(appearanceStream); // Use the constructor with an argument

        // Act
        boolean result = contentStream.setStrokingColorOnDemand(nullColor);

        // Assert
        assertFalse(result, "Expected setStrokingColorOnDemand to return false for a null color.");
    }

    @Test
    void testSetStrokingColorOnDemand_WithEmptyColorComponents_ShouldReturnFalse() throws IOException {
        // Arrange
        PDColor emptyColor = new PDColor(new float[]{}, PDColor.COLORSPACE_RGB); // Use a valid color space
        PDAppearanceStream appearanceStream = new PDAppearanceStream(new COSStream()); // Create a valid appearance stream
        PDAppearanceContentStream contentStream = new PDAppearanceContentStream(appearanceStream); // Use the constructor with an argument

        // Act
        boolean result = contentStream.setStrokingColorOnDemand(emptyColor);

        // Assert
        assertFalse(result, "Expected setStrokingColorOnDemand to return false for a color with no components.");
    }
}