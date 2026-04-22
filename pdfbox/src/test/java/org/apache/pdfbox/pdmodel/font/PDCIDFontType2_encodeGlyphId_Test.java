package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

class PDCIDFontType2_encodeGlyphId_Test {

    @Test
    void encodeGlyphId_zero() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 0;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)0, result[0]);
        Assertions.assertEquals((byte)0, result[1]);
    }

    @Test
    void encodeGlyphId_smallPositive() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 1;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)0, result[0]);
        Assertions.assertEquals((byte)1, result[1]);
    }

    @Test
    void encodeGlyphId_maxSingleByte() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 255;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)0, result[0]);
        Assertions.assertEquals((byte)-1, result[1]);
    }

    @Test
    void encodeGlyphId_minTwoBytes() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 256;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)1, result[0]);
        Assertions.assertEquals((byte)0, result[1]);
    }

    @Test
    void encodeGlyphId_max16BitValue() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 65535;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)-1, result[0]);
        Assertions.assertEquals((byte)-1, result[1]);
    }

    @Test
    void encodeGlyphId_exceeds16BitValue() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = 65536;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)0, result[0]);
        Assertions.assertEquals((byte)0, result[1]);
    }

    @Test
    void encodeGlyphId_negativeValue() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int glyphId = -1;

        // Method calls
        byte[] result = instance.encodeGlyphId(glyphId);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals((byte)-1, result[0]);
        Assertions.assertEquals((byte)-1, result[1]);
    }
}