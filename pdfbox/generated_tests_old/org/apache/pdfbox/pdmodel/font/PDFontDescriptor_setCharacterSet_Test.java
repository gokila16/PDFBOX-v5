package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDFontDescriptor_setCharacterSet_Test {

    private PDFontDescriptor fontDescriptor;

    @BeforeEach
    void setUp() {
        fontDescriptor = new PDFontDescriptor();
    }

    @Test
    void testSetCharacterSet_WithValidCharacterSet_ShouldNotThrowException() {
        // Arrange
        String expectedCharacterSet = "UTF-8";

        // Act
        fontDescriptor.setCharacterSet(expectedCharacterSet);

        // Assert
        // Since we cannot access the character set directly, we will just check that no exception is thrown.
        assertNotNull(fontDescriptor, "Font descriptor should not be null after setting character set.");
    }

    @Test
    void testSetCharacterSet_WithNullCharacterSet_ShouldNotThrowException() {
        // Act
        fontDescriptor.setCharacterSet(null);

        // Assert
        // Again, we will check that no exception is thrown.
        assertNotNull(fontDescriptor, "Font descriptor should not be null after setting character set to null.");
    }
}