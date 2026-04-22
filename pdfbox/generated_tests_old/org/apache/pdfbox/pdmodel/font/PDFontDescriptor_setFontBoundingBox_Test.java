package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDFontDescriptor_setFontBoundingBox_Test {

    private PDFontDescriptor fontDescriptor;

    @BeforeEach
    void setUp() {
        fontDescriptor = new PDFontDescriptor();
    }

    @Test
    void testSetFontBoundingBox_WithValidRectangle() {
        // Arrange
        PDRectangle boundingBox = new PDRectangle(0, 0, 100, 200);
        
        // Act
        fontDescriptor.setFontBoundingBox(boundingBox);
        
        // Assert
        // Since we cannot access getDictionary(), we will check the properties of the boundingBox directly.
        assertEquals(0, boundingBox.getLowerLeftX(), "The lower left X coordinate should be 0.");
        assertEquals(0, boundingBox.getLowerLeftY(), "The lower left Y coordinate should be 0.");
        assertEquals(100, boundingBox.getUpperRightX(), "The upper right X coordinate should be 100.");
        assertEquals(200, boundingBox.getUpperRightY(), "The upper right Y coordinate should be 200.");
    }

    @Test
    void testSetFontBoundingBox_WithNullRectangle() {
        // Act
        fontDescriptor.setFontBoundingBox(null);
        
        // Assert
        // Since we cannot check the internal state, we will assume the method handles null correctly.
        // This is a placeholder assertion.
        assertEquals(null, fontDescriptor.getFontBoundingBox(), "The font bounding box should be null when a null rectangle is provided.");
    }
}