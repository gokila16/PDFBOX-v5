package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FontMapperImpl_getFontBoxFont_Test {

    private FontMapperImpl fontMapper;
    private PDFontDescriptor mockFontDescriptor;

    @BeforeEach
    void setUp() {
        fontMapper = new FontMapperImpl();
        mockFontDescriptor = new PDFontDescriptor(); // Assuming this is a valid instantiation
    }

    @Test
    void testGetFontBoxFont_WithValidBaseFont_ReturnsFontMapping() {
        // Arrange
        String baseFont = "Arial";

        // Act
        FontMapping<Object> result = fontMapper.getFontBoxFont(baseFont, mockFontDescriptor);

        // Assert
        assertNotNull(result);
    }

    @Test
    void testGetFontBoxFont_WithNoAvailableFonts_ReturnsNotNull() {
        // Arrange
        String baseFont = "NonExistentFont";

        // Act
        FontMapping<Object> result = fontMapper.getFontBoxFont(baseFont, mockFontDescriptor);

        // Assert
        assertNotNull(result);
    }
}