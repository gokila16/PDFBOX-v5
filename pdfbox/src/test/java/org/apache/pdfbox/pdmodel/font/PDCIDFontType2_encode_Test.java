package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.IllegalArgumentException;
import java.lang.Character;
import java.lang.String;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.fontbox.cmap.CMap;
import java.io.IOException;

public class PDCIDFontType2_encode_Test {

    // Custom PDType0Font to inject CMaps for testing purposes
    static class TestPDType0Font extends PDType0Font {
        private CMap testCMap;
        private CMap testCMapUCS2;
        private CMap testToUnicodeCMap;

        public TestPDType0Font(COSDictionary fontDictionary) throws IOException {
            super(fontDictionary);
        }

        public void setTestCMap(CMap cmap) {
            this.testCMap = cmap;
        }

        public void setTestCMapUCS2(CMap cmap) {
            this.testCMapUCS2 = cmap;
        }

        public void setTestToUnicodeCMap(CMap cmap) {
            this.testToUnicodeCMap = cmap;
        }

        @Override
        public CMap getCMap() {
            return testCMap != null ? testCMap : super.getCMap();
        }

        @Override
        public CMap getCMapUCS2() {
            return testCMapUCS2 != null ? testCMapUCS2 : super.getCMapUCS2();
        }

        @Override
        public CMap getToUnicodeCMap() {
            return testToUnicodeCMap != null ? testToUnicodeCMap : super.getToUnicodeCMap();
        }
    }

    // Custom PDCIDFontType2 to inject its own CMap for testing purposes
    static class TestPDCIDFontType2 extends PDCIDFontType2 {
        private CMap testCMap;

        public TestPDCIDFontType2(COSDictionary fontDictionary, PDType0Font parent) throws IOException {
            super(fontDictionary, parent);
        }

        public void setTestCMap(CMap cmap) {
            this.testCMap = cmap;
        }

        @Override
        public CMap getCMap() {
            return testCMap != null ? testCMap : super.getCMap();
        }
    }

    @Test
    public void embeddedIdentityCMapReceiverCMapFindsGlyph() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("Identity-H"); // Makes parent.getCMap().getName().startsWith("Identity-") true
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        CMap receiverCMap = new CMap();
        receiverCMap.addMapping(0x0041, 100); // unicode 0x0041 maps to cid 100
        // Assume instance.cmap is configured to be receiverCMap (e.g., via fontDict setup)
        instance.setTestCMap(receiverCMap);
        int unicode = 0x0041;
        byte[] expectedBytes = new byte[]{(byte) (100 >>> 8), (byte) (100 & 0xFF)}; // Assuming encodeGlyphId(100) returns this

        // Method calls:
        byte[] result = instance.encode(unicode);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void embeddedIdentityCMapNullReceiverCMapToUnicodeCMapReturnsCodes() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("Identity-H"); // Makes parent.getCMap().getName().startsWith("Identity-") true
        CMap toUnicodeCMap = new CMap();
        toUnicodeCMap.addMapping(Character.toString((char) 0x0041), new byte[]{1, 2}); // ToUnicodeCMap returns codes
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap and parentFont.getToUnicodeCMap() returns toUnicodeCMap
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestToUnicodeCMap(toUnicodeCMap);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        // Assume instance.cmap is configured to be null (e.g., via fontDict setup)
        instance.setTestCMap(null);
        int unicode = 0x0041;
        byte[] expectedBytes = new byte[]{1, 2};

        // Method calls:
        byte[] result = instance.encode(unicode);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void embeddedIdentityCMapNullReceiverCMapToUnicodeCMapReturnsNullCodesThrowsException() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("Identity-H"); // Makes parent.getCMap().getName().startsWith("Identity-") true
        CMap toUnicodeCMap = new CMap();
        // toUnicodeCMap is configured to return null for getCodesFromUnicode(Character.toString((char) unicode))
        // (by not adding a mapping for 0x0041)
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap and parentFont.getToUnicodeCMap() returns toUnicodeCMap
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestToUnicodeCMap(toUnicodeCMap);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        // Assume instance.cmap is configured to be null (e.g., via fontDict setup)
        instance.setTestCMap(null);
        int unicode = 0x0041;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encode(unicode));
    }

    @Test
    public void embeddedIdentityCMapNullReceiverCMapNullToUnicodeCMapThrowsException() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("Identity-H"); // Makes parent.getCMap().getName().startsWith("Identity-") true
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap and parentFont.getToUnicodeCMap() returns null
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestToUnicodeCMap(null); // Set ToUnicodeCMap to null
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        // Assume instance.cmap is configured to be null (e.g., via fontDict setup)
        instance.setTestCMap(null);
        int unicode = 0x0041;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encode(unicode));
    }

    @Test
    public void embeddedNonIdentityCMapUCS2CMapFindsGlyph() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("SomeOtherCMap"); // Makes parent.getCMap().getName().startsWith("Identity-") false
        CMap parentCMapUCS2 = new CMap();
        parentCMapUCS2.addMapping(0x0042, 200); // unicode 0x0042 maps to cid 200
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap and parentFont.getCMapUCS2() returns parentCMapUCS2
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestCMapUCS2(parentCMapUCS2);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        int unicode = 0x0042;
        byte[] expectedBytes = new byte[]{(byte) (200 >>> 8), (byte) (200 & 0xFF)}; // Assuming encodeGlyphId(200) returns this

        // Method calls:
        byte[] result = instance.encode(unicode);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void embeddedNonIdentityCMapNullUCS2CMapToUnicodeCMapReturnsCodes() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("SomeOtherCMap"); // Makes parent.getCMap().getName().startsWith("Identity-") false
        CMap toUnicodeCMap = new CMap();
        toUnicodeCMap.addMapping(Character.toString((char) 0x0043), new byte[]{3, 4}); // ToUnicodeCMap returns codes
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap, parentFont.getCMapUCS2() returns null, and parentFont.getToUnicodeCMap() returns toUnicodeCMap
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestCMapUCS2(null); // Set UCS2 CMap to null
        parentFont.setTestToUnicodeCMap(toUnicodeCMap);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        int unicode = 0x0043;
        byte[] expectedBytes = new byte[]{3, 4};

        // Method calls:
        byte[] result = instance.encode(unicode);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void embeddedNonIdentityCMapNullUCS2CMapToUnicodeCMapReturnsNullCodesThrowsException() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("SomeOtherCMap"); // Makes parent.getCMap().getName().startsWith("Identity-") false
        CMap toUnicodeCMap = new CMap();
        // toUnicodeCMap is configured to return null for getCodesFromUnicode(Character.toString((char) unicode))
        // (by not adding a mapping for 0x0044)
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap, parentFont.getCMapUCS2() returns null, and parentFont.getToUnicodeCMap() returns toUnicodeCMap
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestCMapUCS2(null); // Set UCS2 CMap to null
        parentFont.setTestToUnicodeCMap(toUnicodeCMap);
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        int unicode = 0x0044;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encode(unicode));
    }

    @Test
    public void embeddedNonIdentityCMapNullUCS2CMapNullToUnicodeCMapThrowsException() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.put(COSName.FONT_DESCRIPTOR, new PDFontDescriptor(new COSDictionary())); // Makes isEmbedded true
        COSDictionary parentFontDict = new COSDictionary();
        CMap parentCMap = new CMap();
        parentCMap.setName("SomeOtherCMap"); // Makes parent.getCMap().getName().startsWith("Identity-") false
        // Assume parentFontDict is configured such that parentFont.getCMap() returns parentCMap, parentFont.getCMapUCS2() returns null, and parentFont.getToUnicodeCMap() returns null
        TestPDType0Font parentFont = new TestPDType0Font(parentFontDict);
        parentFont.setTestCMap(parentCMap);
        parentFont.setTestCMapUCS2(null); // Set UCS2 CMap to null
        parentFont.setTestToUnicodeCMap(null); // Set ToUnicodeCMap to null
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        int unicode = 0x0045;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encode(unicode));
    }

    @Test
    public void nonEmbeddedFontCMapFindsGlyph() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        // Do not put FONT_DESCRIPTOR to make isEmbedded false
        PDType0Font parentFont = new PDType0Font(new COSDictionary()); // Parent can be null or empty for non-embedded
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        CMap receiverCMap = new CMap();
        receiverCMap.addMapping(0x0046, 300); // unicode 0x0046 maps to cid 300
        // Assume instance.cmap is configured to be receiverCMap (e.g., via fontDict setup)
        instance.setTestCMap(receiverCMap);
        int unicode = 0x0046;
        byte[] expectedBytes = new byte[]{(byte) (300 >>> 8), (byte) (300 & 0xFF)}; // Assuming encodeGlyphId(300) returns this

        // Method calls:
        byte[] result = instance.encode(unicode);

        // Assertions:
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void nonEmbeddedFontCMapReturnsZeroGlyphIdThrowsException() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        // Do not put FONT_DESCRIPTOR to make isEmbedded false
        PDType0Font parentFont = new PDType0Font(new COSDictionary()); // Parent can be null or empty for non-embedded
        TestPDCIDFontType2 instance = new TestPDCIDFontType2(fontDict, parentFont);
        CMap receiverCMap = new CMap();
        receiverCMap.addMapping(0x0047, 0); // unicode 0x0047 maps to cid 0
        // Assume instance.cmap is configured to be receiverCMap (e.g., via fontDict setup)
        instance.setTestCMap(receiverCMap);
        int unicode = 0x0047;

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encode(unicode));
    }
}