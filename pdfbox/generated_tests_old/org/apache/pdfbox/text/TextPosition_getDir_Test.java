package org.apache.pdfbox.text;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.util.Matrix; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.font.PDFont; // Import PDFont if needed
import org.apache.pdfbox.pdmodel.font.PDType1Font; // Use a concrete implementation of PDFont
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TextPosition_getDir_Test {

    private TextPosition textPosition;

    @BeforeEach
    void setUp() {
        // Create a TextPosition instance with dummy parameters
        // Use a concrete implementation of PDFont
        textPosition = new TextPosition(0, 0, 0, new Matrix(1, 0, 0, 1, 0, 0), 12, 0, 0, 0, "Sample", new int[]{}, PDType1Font.HELVETICA, 0, 0);
    }

    @Test
    void testGetDir_LeftToRight() {
        // Arrange
        textPosition.setTextMatrix(new Matrix(12, 0, 0, 12, 0, 0)); // left to right

        // Act
        float direction = textPosition.getDir();

        // Assert
        assertEquals(0, direction, "Direction should be 0 for left to right text.");
    }

    @Test
    void testGetDir_RightToLeft() {
        // Arrange
        textPosition.setTextMatrix(new Matrix(-12, 0, 0, -12, 0, 0)); // right to left (upside down)

        // Act
        float direction = textPosition.getDir();

        // Assert
        assertEquals(180, direction, "Direction should be 180 for right to left text.");
    }

    @Test
    void testGetDir_Up() {
        // Arrange
        textPosition.setTextMatrix(new Matrix(0, 12, -12, 0, 0, 0)); // up

        // Act
        float direction = textPosition.getDir();

        // Assert
        assertEquals(90, direction, "Direction should be 90 for upward text.");
    }

    @Test
    void testGetDir_Down() {
        // Arrange
        textPosition.setTextMatrix(new Matrix(0, -12, 12, 0, 0, 0)); // down

        // Act
        float direction = textPosition.getDir();

        // Assert
        assertEquals(270, direction, "Direction should be 270 for downward text.");
    }

    @Test
    void testGetDir_DefaultDirection() {
        // Arrange
        textPosition.setTextMatrix(new Matrix(0, 0, 0, 0, 0, 0)); // no specific direction

        // Act
        float direction = textPosition.getDir();

        // Assert
        assertEquals(0, direction, "Direction should default to 0 when no specific direction is set.");
    }
}