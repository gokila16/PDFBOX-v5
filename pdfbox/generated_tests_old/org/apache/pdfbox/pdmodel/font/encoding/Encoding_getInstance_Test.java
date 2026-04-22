package org.apache.pdfbox.pdmodel.font.encoding;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName; // Importing COSName
import org.junit.jupiter.api.Test;

class Encoding_getInstance_Test {

    @Test
    void testGetInstanceWithStandardEncoding() {
        // Arrange
        COSName encodingName = COSName.STANDARD_ENCODING;

        // Act
        Encoding result = Encoding.getInstance(encodingName);

        // Assert
        assertEquals(StandardEncoding.INSTANCE, result, "Expected StandardEncoding instance for STANDARD_ENCODING");
    }

    @Test
    void testGetInstanceWithWinAnsiEncoding() {
        // Arrange
        COSName encodingName = COSName.WIN_ANSI_ENCODING;

        // Act
        Encoding result = Encoding.getInstance(encodingName);

        // Assert
        assertEquals(WinAnsiEncoding.INSTANCE, result, "Expected WinAnsiEncoding instance for WIN_ANSI_ENCODING");
    }

    @Test
    void testGetInstanceWithMacRomanEncoding() {
        // Arrange
        COSName encodingName = COSName.MAC_ROMAN_ENCODING;

        // Act
        Encoding result = Encoding.getInstance(encodingName);

        // Assert
        assertEquals(MacRomanEncoding.INSTANCE, result, "Expected MacRomanEncoding instance for MAC_ROMAN_ENCODING");
    }

    @Test
    void testGetInstanceWithMacExpertEncoding() {
        // Arrange
        COSName encodingName = COSName.MAC_EXPERT_ENCODING;

        // Act
        Encoding result = Encoding.getInstance(encodingName);

        // Assert
        assertEquals(MacExpertEncoding.INSTANCE, result, "Expected MacExpertEncoding instance for MAC_EXPERT_ENCODING");
    }

    @Test
    void testGetInstanceWithUnknownEncoding() {
        // Arrange
        COSName encodingName = COSName.getPDFName("UNKNOWN_ENCODING"); // Use getPDFName to create a COSName

        // Act
        Encoding result = Encoding.getInstance(encodingName);

        // Assert
        assertNull(result, "Expected null for unknown encoding name");
    }
}