package org.apache.pdfbox.pdmodel.graphics.blend;

import org.junit.jupiter.api.Test;

import java.awt.AlphaComposite;
import java.awt.Composite;

import static org.junit.jupiter.api.Assertions.*;

class BlendComposite_getInstance_Test {

    @Test
    void testGetInstance_WithNormalBlendMode_AndValidAlpha() {
        // Arrange
        BlendMode blendMode = BlendMode.NORMAL;
        float constantAlpha = 0.5f;

        // Act
        Composite result = BlendComposite.getInstance(blendMode, constantAlpha);

        // Assert
        assertNotNull(result);
        assertTrue(result instanceof AlphaComposite);
        assertEquals(AlphaComposite.SRC_OVER, ((AlphaComposite) result).getRule());
        assertEquals(0.5f, ((AlphaComposite) result).getAlpha(), 0.01f);
    }

    @Test
    void testGetInstance_WithNormalBlendMode_AndAlphaClippedToZero() {
        // Arrange
        BlendMode blendMode = BlendMode.NORMAL;
        float constantAlpha = -0.2f; // Invalid alpha, should be clipped to 0

        // Act
        Composite result = BlendComposite.getInstance(blendMode, constantAlpha);

        // Assert
        assertNotNull(result);
        assertTrue(result instanceof AlphaComposite);
        assertEquals(AlphaComposite.SRC_OVER, ((AlphaComposite) result).getRule());
        assertEquals(0.0f, ((AlphaComposite) result).getAlpha(), 0.01f);
    }

    @Test
    void testGetInstance_WithNormalBlendMode_AndAlphaClippedToOne() {
        // Arrange
        BlendMode blendMode = BlendMode.NORMAL;
        float constantAlpha = 1.5f; // Invalid alpha, should be clipped to 1

        // Act
        Composite result = BlendComposite.getInstance(blendMode, constantAlpha);

        // Assert
        assertNotNull(result);
        assertTrue(result instanceof AlphaComposite);
        assertEquals(AlphaComposite.SRC_OVER, ((AlphaComposite) result).getRule());
        assertEquals(1.0f, ((AlphaComposite) result).getAlpha(), 0.01f);
    }

    @Test
    void testGetInstance_WithNullBlendMode_ThrowsIllegalArgumentException() {
        // Arrange
        BlendMode blendMode = null;
        float constantAlpha = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            BlendComposite.getInstance(blendMode, constantAlpha);
        });
        assertEquals("blendMode parameter cannot be null", exception.getMessage());
    }
}