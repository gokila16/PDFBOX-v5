package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;

// Assuming COSDictionary and PDType0Font are available in the classpath
// as they are part of the Apache PDFBox library.
// The PDCIDFontType2 class itself is also assumed to be available.

public class PDCIDFontType2_encodeGlyphId_Test {

    @Test
    void encodeGlyphId_zeroGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 0;

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0x00, (byte)0x00 };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_smallPositiveGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 1;

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0x00, (byte)0x01 };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_maxSingleByteGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 255; // 0xFF

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0x00, (byte)0xFF };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_minTwoByteGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 256; // 0x0100

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0x01, (byte)0x00 };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_max16BitGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 65535; // 0xFFFF

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0xFF, (byte)0xFF };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_midRangeTwoByteGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 12345; // 0x3039

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0x30, (byte)0x39 };
        Assertions.assertArrayEquals(expected, actualResult);
    }

    @Test
    void encodeGlyphId_negativeGlyphId() throws Exception {
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = -1; // Represents 0xFFFFFFFF in 32-bit int, which should map to 0xFFFF for 16-bit

        // Method calls:
        byte[] actualResult = instance.encodeGlyphId(glyphId);

        // Assertions:
        byte[] expected = { (byte)0xFF, (byte)0xFF };
        Assertions.assertArrayEquals(expected, actualResult);
    }
}