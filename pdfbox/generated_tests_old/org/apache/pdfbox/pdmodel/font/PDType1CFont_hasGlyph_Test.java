package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

class PDType1CFont_hasGlyph_Test {

    @Test
    void testHasGlyph_WithValidCode_ReturnsTrue() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont font = new PDType1CFont(cosDictionary); // Pass the COSDictionary to the constructor
        int validCode = 45; // Example code for hyphen

        // Act
        boolean result = font.hasGlyph(validCode);

        // Assert
        assertTrue(result, "Expected hasGlyph to return true for valid hyphen code.");
    }

    @Test
    void testHasGlyph_WithNonExistentGlyph_ReturnsFalse() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont font = new PDType1CFont(cosDictionary); // Pass the COSDictionary to the constructor
        int nonExistentCode = 999; // Example code that does not correspond to any glyph

        // Act
        boolean result = font.hasGlyph(nonExistentCode);

        // Assert
        assertFalse(result, "Expected hasGlyph to return false for non-existent glyph code.");
    }

    @Test
    void testHasGlyph_WithNbspaceCode_ReturnsFalse() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont font = new PDType1CFont(cosDictionary); // Pass the COSDictionary to the constructor
        int nbspaceCode = 160; // Example code for nbspace

        // Act
        boolean result = font.hasGlyph(nbspaceCode);

        // Assert
        assertFalse(result, "Expected hasGlyph to return false for nbspace code, as it is not defined.");
    }

    @Test
    void testHasGlyph_WithSfthyphenCode_ReturnsTrueForHyphen() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont font = new PDType1CFont(cosDictionary); // Pass the COSDictionary to the constructor
        int sfthyphenCode = 45; // Example code for sfthyphen

        // Act
        boolean result = font.hasGlyph(sfthyphenCode);

        // Assert
        assertTrue(result, "Expected hasGlyph to return true for sfthyphen code, which should map to hyphen.");
    }
}