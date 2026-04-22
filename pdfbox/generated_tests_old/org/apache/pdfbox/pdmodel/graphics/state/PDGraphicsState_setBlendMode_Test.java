package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Placeholder for BlendMode if it is not available in the context
enum BlendMode {
    NORMAL
}

class PDGraphicsState_setBlendMode_Test {

    @Test
    void testSetBlendMode_ValidBlendMode_SetsBlendModeCorrectly() {
        // Arrange
        PDRectangle rectangle = new PDRectangle(0, 0, 100, 100); // Create a PDRectangle
        PDGraphicsState graphicsState = new PDGraphicsState(rectangle); // Pass the rectangle to the constructor
        BlendMode expectedBlendMode = BlendMode.NORMAL; // Assuming BlendMode.NORMAL is a valid enum value

        // Act
        graphicsState.setBlendMode(expectedBlendMode);

        // Assert
        assertEquals(expectedBlendMode, graphicsState.getBlendMode(), "The blend mode should be set correctly.");
    }

    @Test
    void testSetBlendMode_NullBlendMode_ThrowsIllegalArgumentException() {
        // Arrange
        PDRectangle rectangle = new PDRectangle(0, 0, 100, 100); // Create a PDRectangle
        PDGraphicsState graphicsState = new PDGraphicsState(rectangle); // Pass the rectangle to the constructor

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            graphicsState.setBlendMode(null);
        });

        assertEquals("blendMode parameter cannot be null", exception.getMessage(), "The exception message should indicate that blendMode cannot be null.");
    }
}