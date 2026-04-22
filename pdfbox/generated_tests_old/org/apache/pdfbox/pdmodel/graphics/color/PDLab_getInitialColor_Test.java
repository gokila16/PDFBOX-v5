package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDLab_getInitialColor_Test {

    private PDLab pdLab;

    @BeforeEach
    void setUp() {
        pdLab = new PDLab();
    }

    @Test
    void testGetInitialColor_WhenInitialColorIsNull_ShouldReturnNewPDColor() {
        // Act
        PDColor initialColor = pdLab.getInitialColor();

        // Assert
        assertNotNull(initialColor, "The initial color should not be null.");
        assertArrayEquals(new float[]{0, Math.max(0, pdLab.getARange().getMin()), Math.max(0, pdLab.getBRange().getMin())}, 
                          initialColor.getComponents(), 
                          "The components of the initial color do not match the expected values.");
    }

    @Test
    void testGetInitialColor_WhenCalledMultipleTimes_ShouldReturnSameInstance() {
        // Arrange
        PDColor firstCallColor = pdLab.getInitialColor();

        // Act
        PDColor secondCallColor = pdLab.getInitialColor();

        // Assert
        assertNotNull(firstCallColor, "The first call color should not be null.");
        assertNotNull(secondCallColor, "The second call color should not be null.");
        assertArrayEquals(firstCallColor.getComponents(), secondCallColor.getComponents(), 
                          "Subsequent calls to getInitialColor should return the same instance.");
    }
}