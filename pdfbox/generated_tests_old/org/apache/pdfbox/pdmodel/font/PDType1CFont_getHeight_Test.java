package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDType1CFont_getHeight_Test {

    private PDType1CFont font;
    private Map<String, Float> glyphHeights;

    @BeforeEach
    void setUp() {
        glyphHeights = new HashMap<>();
        // Create a COSDictionary to pass to the PDType1CFont constructor
        COSDictionary cosDictionary = new COSDictionary();
        font = new PDType1CFont(cosDictionary); // Only pass the COSDictionary
    }

    @Test
    void testGetHeight_WhenGlyphHeightIsCached_ReturnsCachedHeight() throws IOException {
        // Arrange
        int code = 65; // Assuming this corresponds to 'A'
        String glyphName = font.codeToName(code);
        float expectedHeight = 10.5f;
        glyphHeights.put(glyphName, expectedHeight);

        // Act
        float actualHeight = font.getHeight(code);

        // Assert
        assertEquals(expectedHeight, actualHeight, "The height should match the cached value.");
    }

    @Test
    void testGetHeight_WhenNoGlyphHeightIsCached_ReturnsZero() throws IOException {
        // Arrange
        int code = 66; // Assuming this corresponds to 'B'

        // Act
        float actualHeight = font.getHeight(code);

        // Assert
        assertEquals(0.0f, actualHeight, "The height should be zero when no height is cached.");
    }
}