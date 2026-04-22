package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

class PDSimpleFont_isSymbolic_Test {

    private PDSimpleFont pdSimpleFont;

    @BeforeEach
    void setUp() {
        pdSimpleFont = mock(PDSimpleFont.class);
    }

    @Test
    void testIsSymbolicReturnsTrueWhenFontIsSymbolic() {
        // Arrange
        when(pdSimpleFont.isFontSymbolic()).thenReturn(true);

        // Act
        boolean result = pdSimpleFont.isSymbolic();

        // Assert
        assertTrue(result, "Expected the font to be symbolic.");
    }

    @Test
    void testIsSymbolicReturnsFalseWhenFontIsNotSymbolic() {
        // Arrange
        when(pdSimpleFont.isFontSymbolic()).thenReturn(false);

        // Act
        boolean result = pdSimpleFont.isSymbolic();

        // Assert
        assertFalse(result, "Expected the font to be non-symbolic.");
    }

    @Test
    void testIsSymbolicAssumesTrueWhenFontSymbolicReturnsNull() {
        // Arrange
        when(pdSimpleFont.isFontSymbolic()).thenReturn(null);

        // Act
        boolean result = pdSimpleFont.isSymbolic();

        // Assert
        assertTrue(result, "Expected the font to be assumed symbolic when isFontSymbolic returns null.");
    }

    @Test
    void testIsSymbolicCachesResult() {
        // Arrange
        when(pdSimpleFont.isFontSymbolic()).thenReturn(true);

        // Act
        boolean firstCallResult = pdSimpleFont.isSymbolic();
        boolean secondCallResult = pdSimpleFont.isSymbolic(); // Should use cached value

        // Assert
        assertTrue(firstCallResult, "Expected the font to be symbolic on first call.");
        assertTrue(secondCallResult, "Expected the font to be symbolic on second call.");
        verify(pdSimpleFont, times(1)).isFontSymbolic(); // Ensure isFontSymbolic is called only once
    }
}