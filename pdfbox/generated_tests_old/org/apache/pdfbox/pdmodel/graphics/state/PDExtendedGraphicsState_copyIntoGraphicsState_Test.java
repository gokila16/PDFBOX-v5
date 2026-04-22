package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDExtendedGraphicsState_copyIntoGraphicsState_Test {

    private PDExtendedGraphicsState extendedGraphicsState;
    private PDGraphicsState graphicsState;

    @BeforeEach
    void setUp() {
        extendedGraphicsState = new PDExtendedGraphicsState();
        graphicsState = new PDGraphicsState(new PDRectangle()); // Provide a PDRectangle to the constructor
    }

    @Test
    void testCopyIntoGraphicsState_withLineWidth() throws IOException {
        // Arrange
        extendedGraphicsState.setLineWidth(2.0f); // Set the line width to 2.0
        extendedGraphicsState.getCOSObject().setItem(COSName.LW, extendedGraphicsState.getLineWidth()); // Set the line width in the COS object

        // Act
        extendedGraphicsState.copyIntoGraphicsState(graphicsState);

        // Assert
        assertEquals(2.0f, graphicsState.getLineWidth(), "Line width should be copied correctly.");
    }

    @Test
    void testCopyIntoGraphicsState_withAlphaConstant() throws IOException {
        // Arrange
        extendedGraphicsState.setStrokingAlphaConstant(0.5f); // Set the stroking alpha constant to 0.5
        extendedGraphicsState.getCOSObject().setItem(COSName.CA, extendedGraphicsState.getStrokingAlphaConstant()); // Set the alpha constant in the COS object

        // Act
        extendedGraphicsState.copyIntoGraphicsState(graphicsState);

        // Assert
        assertEquals(0.5f, graphicsState.getStrokingAlphaConstant(), "Stroking alpha constant should be copied correctly.");
    }

    // Additional tests can be added here for other keys in the dictionary
}