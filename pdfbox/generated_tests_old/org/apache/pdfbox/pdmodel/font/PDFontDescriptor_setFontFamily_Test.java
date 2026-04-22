package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFontDescriptor_setFontFamily_Test {

    private PDFontDescriptor pdfontDescriptor;

    @BeforeEach
    void setUp() {
        pdfontDescriptor = new PDFontDescriptor();
    }

    @Test
    void testSetFontFamily_WithValidFontFamily_ShouldNotThrowException() {
        // Arrange
        String expectedFontFamily = "Arial";

        // Act & Assert
        assertDoesNotThrow(() -> pdfontDescriptor.setFontFamily(expectedFontFamily), 
            "Setting a valid font family should not throw an exception.");
    }

    @Test
    void testSetFontFamily_WithNullFontFamily_ShouldNotThrowException() {
        // Act & Assert
        assertDoesNotThrow(() -> pdfontDescriptor.setFontFamily(null), 
            "Setting a null font family should not throw an exception.");
    }
}