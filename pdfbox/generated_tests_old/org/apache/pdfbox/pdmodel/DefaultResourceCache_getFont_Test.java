package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font; // Using a concrete subclass of PDFont
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

class DefaultResourceCache_getFont_Test {

    private DefaultResourceCache defaultResourceCache;
    private Map<Object, SoftReference<PDFont>> fonts; // Changed COSObject to Object

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        fonts = new HashMap<>();
        defaultResourceCache.setFonts(fonts); // Assuming there's a method to set fonts for testing
    }

    @Test
    void testGetFont_ReturnsNull_WhenFontDoesNotExist() {
        // Arrange
        Object nonExistentFontKey = new Object(); // Use a generic Object as a key

        // Act
        PDFont actualFont = defaultResourceCache.getFont(nonExistentFontKey);

        // Assert
        assertNull(actualFont, "The returned font should be null when the font does not exist in the cache.");
    }

    @Test
    void testGetFont_ReturnsFont_WhenFontExists() {
        // Arrange
        Object fontKey = new Object(); // Use a generic Object as a key
        PDFont expectedFont = PDType1Font.HELVETICA; // Use a concrete instance of PDFont
        fonts.put(fontKey, new SoftReference<>(expectedFont));

        // Act
        PDFont actualFont = defaultResourceCache.getFont(fontKey);

        // Assert
        assertEquals(expectedFont, actualFont, "The returned font should match the expected font.");
    }
}