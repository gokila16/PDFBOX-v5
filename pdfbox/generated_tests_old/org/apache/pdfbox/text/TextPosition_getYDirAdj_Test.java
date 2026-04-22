package org.apache.pdfbox.text;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TextPosition_getYDirAdj_Test {

    private TextPosition textPosition;

    @BeforeEach
    void setUp() {
        // Create a real instance of TextPosition with default values
        // Assuming a constructor exists that takes necessary parameters
        // Replace with actual constructor parameters as needed
        textPosition = new TextPosition(0, 0, 0, 0, 0, 0, 0, 0, 0, 0); // Example constructor
    }

    @Test
    void testGetYDirAdj_WhenDirectionIsZero_ReturnsAdjustedYForUpperLeft() {
        // Arrange
        float pageHeight = 800f;
        float yLowerLeft = 200f;
        textPosition.setDir(0f); // Assuming there's a setter for direction
        textPosition.setY(yLowerLeft); // Assuming there's a setter for Y position
        
        // Act
        float adjustedY = pageHeight - textPosition.getYDirAdj();

        // Assert
        assertEquals(pageHeight - yLowerLeft, adjustedY, 0.001f);
    }

    @Test
    void testGetYDirAdj_WhenDirectionIsOneEighty_ReturnsAdjustedYForUpperLeft() {
        // Arrange
        float pageHeight = 800f;
        float yLowerLeft = 300f;
        textPosition.setDir(180f);
        textPosition.setY(yLowerLeft);
        
        // Act
        float adjustedY = pageHeight - textPosition.getYDirAdj();

        // Assert
        assertEquals(pageHeight - yLowerLeft, adjustedY, 0.001f);
    }

    @Test
    void testGetYDirAdj_WhenDirectionIsNinety_ReturnsAdjustedYForLowerLeft() {
        // Arrange
        float pageWidth = 600f;
        float yLowerLeft = 100f;
        textPosition.setDir(90f);
        textPosition.setY(yLowerLeft);
        
        // Act
        float adjustedY = pageWidth - textPosition.getYDirAdj();

        // Assert
        assertEquals(pageWidth - yLowerLeft, adjustedY, 0.001f);
    }

    @Test
    void testGetYDirAdj_WhenDirectionIsTwoSeventy_ReturnsAdjustedYForLowerLeft() {
        // Arrange
        float pageWidth = 600f;
        float yLowerLeft = 50f;
        textPosition.setDir(270f);
        textPosition.setY(yLowerLeft);
        
        // Act
        float adjustedY = pageWidth - textPosition.getYDirAdj();

        // Assert
        assertEquals(pageWidth - yLowerLeft, adjustedY, 0.001f);
    }
}