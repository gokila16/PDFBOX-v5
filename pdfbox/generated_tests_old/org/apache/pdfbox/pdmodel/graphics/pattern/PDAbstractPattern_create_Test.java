package org.apache.pdfbox.pdmodel.graphics.pattern;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // Ensure this import is included
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern;
import org.junit.jupiter.api.Test;

public class PDAbstractPattern_create_Test {

    @Test
    public void testCreateTilingPattern() throws IOException {
        // Arrange
        COSDictionary tilingPatternDictionary = new COSDictionary();
        tilingPatternDictionary.setInt(COSName.PATTERN_TYPE, PDAbstractPattern.TYPE_TILING_PATTERN);
        
        // Act
        PDAbstractPattern pattern = PDAbstractPattern.create(tilingPatternDictionary, null); // Pass null for resourceCache

        // Assert
        assertInstanceOf(PDTilingPattern.class, pattern, "Expected a PDTilingPattern instance.");
    }

    @Test
    public void testCreateShadingPattern() throws IOException {
        // Arrange
        COSDictionary shadingPatternDictionary = new COSDictionary();
        shadingPatternDictionary.setInt(COSName.PATTERN_TYPE, PDAbstractPattern.TYPE_SHADING_PATTERN);

        // Act
        PDAbstractPattern pattern = PDAbstractPattern.create(shadingPatternDictionary, null);

        // Assert
        assertInstanceOf(PDShadingPattern.class, pattern, "Expected a PDShadingPattern instance.");
    }

    @Test
    public void testCreateUnknownPatternType() {
        // Arrange
        COSDictionary unknownPatternDictionary = new COSDictionary();
        unknownPatternDictionary.setInt(COSName.PATTERN_TYPE, -1); // Invalid pattern type

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDAbstractPattern.create(unknownPatternDictionary, null);
        });
        assertEquals("Error: Unknown pattern type -1", exception.getMessage());
    }
}