package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class PDExtendedGraphicsState_getLineDashPattern_Test {

    @Test
    void testGetLineDashPattern_WithEmptyGraphicsState() {
        // Arrange
        PDExtendedGraphicsState graphicsState = new PDExtendedGraphicsState();

        // Act
        Object lineDashPattern = graphicsState.getLineDashPattern(); // Use Object to avoid PDLineDashPattern

        // Assert
        assertNull(lineDashPattern, "Expected line dash pattern to be null for empty graphics state");
    }

    // Additional tests can be added here as needed, but they must comply with the constraints.
}