package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.io.IOException;

public class PDCIDFontType2_encodeGlyphId_Test {

    @Test
    public void testEncodeGlyphId_withValidGlyphId() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Mock or create a real instance as needed
        PDType0Font pdType0Font = new PDType0Font(cosDictionary); // Mock or create a real instance as needed
        PDCIDFontType2 font = new PDCIDFontType2(cosDictionary, pdType0Font);
        int glyphId = 258; // Example glyph ID

        // Act
        byte[] encodedGlyphId = font.encodeGlyphId(glyphId);

        // Assert
        byte[] expectedOutput = new byte[] { 0, 2 }; // 258 in 2-byte representation
        assertArrayEquals(expectedOutput, encodedGlyphId, "The encoded glyph ID should match the expected byte array.");
    }

    @Test
    public void testEncodeGlyphId_withZeroGlyphId() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Mock or create a real instance as needed
        PDType0Font pdType0Font = new PDType0Font(cosDictionary); // Mock or create a real instance as needed
        PDCIDFontType2 font = new PDCIDFontType2(cosDictionary, pdType0Font);
        int glyphId = 0; // Edge case for glyph ID

        // Act
        byte[] encodedGlyphId = font.encodeGlyphId(glyphId);

        // Assert
        byte[] expectedOutput = new byte[] { 0, 0 }; // 0 in 2-byte representation
        assertArrayEquals(expectedOutput, encodedGlyphId, "The encoded glyph ID for zero should be [0, 0].");
    }

    @Test
    public void testEncodeGlyphId_withMaxGlyphId() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Mock or create a real instance as needed
        PDType0Font pdType0Font = new PDType0Font(cosDictionary); // Mock or create a real instance as needed
        PDCIDFontType2 font = new PDCIDFontType2(cosDictionary, pdType0Font);
        int glyphId = 65535; // Maximum value for a 16-bit unsigned integer

        // Act
        byte[] encodedGlyphId = font.encodeGlyphId(glyphId);

        // Assert
        byte[] expectedOutput = new byte[] { (byte) 255, (byte) 255 }; // 65535 in 2-byte representation
        assertArrayEquals(expectedOutput, encodedGlyphId, "The encoded glyph ID for maximum value should be [255, 255].");
    }
}