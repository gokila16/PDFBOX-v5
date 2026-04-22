package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Mock implementation of PDType0Font for testing purposes
class MockPDType0Font extends PDType0Font {
    public MockPDType0Font(COSDictionary fontDictionary) {
        super(fontDictionary);
    }

    @Override
    public int encode(int code) {
        return code; // Simple encoding for testing
    }
}

class PDCIDFont_getFontDescriptor_Test {

    private PDCIDFont cidFont;
    private COSDictionary fontDictionary;

    // Concrete subclass of PDCIDFont for testing
    private static class TestPDCIDFont extends PDCIDFont {
        public TestPDCIDFont(COSDictionary fontDictionary, PDType0Font type0Font) {
            super(fontDictionary, type0Font);
        }

        @Override
        public PDFontDescriptor getFontDescriptor() {
            // Return a simple PDFontDescriptor for testing
            PDFontDescriptor descriptor = new PDFontDescriptor() {
                @Override
                public String getFontName() {
                    return ((COSDictionary) getCOSObject().getDictionaryObject(COSName.FONT_DESC)).getString(COSName.FONT_NAME);
                }
            };
            return descriptor;
        }

        @Override
        public int encode(int code) {
            return code; // Simple encoding for testing
        }
    }

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary with a FONT_DESC entry
        fontDictionary = new COSDictionary();
        COSDictionary fontDesc = new COSDictionary();
        fontDesc.setItem(COSName.FONT_NAME, COSName.getPDFName("TestFont"));
        fontDictionary.setItem(COSName.FONT_DESC, fontDesc);

        // Initialize the concrete subclass of PDCIDFont with the mock dictionary and a MockPDType0Font
        cidFont = new TestPDCIDFont(fontDictionary, new MockPDType0Font(fontDictionary));
    }

    @Test
    void testGetFontDescriptor_WhenFontDescriptorIsNull_ShouldReturnNewFontDescriptor() {
        // Act
        PDFontDescriptor fontDescriptor = cidFont.getFontDescriptor();

        // Assert
        assertNotNull(fontDescriptor, "Font descriptor should not be null after calling getFontDescriptor.");
        assertEquals("TestFont", fontDescriptor.getFontName(), "Font name should match the expected value.");
    }

    @Test
    void testGetFontDescriptor_WhenFontDescriptorIsAlreadyInitialized_ShouldReturnSameInstance() {
        // Act
        PDFontDescriptor firstCall = cidFont.getFontDescriptor();
        PDFontDescriptor secondCall = cidFont.getFontDescriptor();

        // Assert
        assertNotNull(firstCall, "Font descriptor should not be null.");
        assertEquals(firstCall, secondCall, "Subsequent calls should return the same instance of font descriptor.");
    }
}