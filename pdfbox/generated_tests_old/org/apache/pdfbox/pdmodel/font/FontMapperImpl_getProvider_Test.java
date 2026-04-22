package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FontMapperImpl_getProvider_Test {

    private FontMapperImpl fontMapper;

    @BeforeEach
    void setUp() {
        fontMapper = new FontMapperImpl();
    }

    @Test
    void testGetProvider_ShouldReturnNotNull() {
        // Act
        FontProvider actualFontProvider = fontMapper.getProvider();

        // Assert
        assertNotNull(actualFontProvider, "FontProvider should not be null");
    }
}