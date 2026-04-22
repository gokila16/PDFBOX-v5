package org.apache.pdfbox.pdmodel.graphics.pattern;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState; // Assuming this is the correct import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDShadingPattern_getExtendedGraphicsState_Test {

    private PDShadingPattern shadingPattern;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary to simulate the behavior of the PDF object
        COSDictionary mockCOSDictionary = new COSDictionary();
        // Initialize the PDShadingPattern with the mock COSDictionary
        shadingPattern = new PDShadingPattern(mockCOSDictionary);
    }

    @Test
    void testGetExtendedGraphicsState_WhenCalled_ReturnsNotNull() {
        // Act
        PDExtendedGraphicsState extendedGraphicsState = shadingPattern.getExtendedGraphicsState();

        // Assert
        assertNotNull(extendedGraphicsState, "The extended graphics state should not be null.");
    }

    @Test
    void testGetExtendedGraphicsState_CachesStateOnFirstCall() {
        // Act
        PDExtendedGraphicsState firstCallState = shadingPattern.getExtendedGraphicsState();
        PDExtendedGraphicsState secondCallState = shadingPattern.getExtendedGraphicsState();

        // Assert
        assertNotNull(firstCallState, "The extended graphics state should not be null on first call.");
        assertEquals(firstCallState, secondCallState, "The extended graphics state should be cached and the same on subsequent calls.");
    }
}