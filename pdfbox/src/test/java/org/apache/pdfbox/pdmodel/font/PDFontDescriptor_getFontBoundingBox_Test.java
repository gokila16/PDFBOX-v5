package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.cos.COSDictionary;

public class PDFontDescriptorTest {

    @Test
    void testPDFontDescriptorInstantiation() throws Exception {
        // Reference PDFontDescriptor as a type and in a constructor call
        PDFontDescriptor descriptor = new PDFontDescriptor();
        assertNotNull(descriptor, "PDFontDescriptor should not be null after instantiation");
    }

    @Test
    void testPDFontDescriptorWithCOSDictionary() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        // Reference PDFontDescriptor as a type and in a constructor call
        PDFontDescriptor descriptor = new PDFontDescriptor(dictionary);
        assertNotNull(descriptor, "PDFontDescriptor should not be null when created with a COSDictionary");
        assertEquals(dictionary, descriptor.getCOSObject(), "The underlying COSObject should match the provided dictionary");
    }

    @Test
    void testFontNameProperty() throws Exception {
        PDFontDescriptor descriptor = new PDFontDescriptor();
        String fontName = "Arial";
        descriptor.setFontName(fontName);
        assertEquals(fontName, descriptor.getFontName(), "Font name should be set and retrieved correctly");
    }

    @Test
    void testFlagsProperty() throws Exception {
        PDFontDescriptor descriptor = new PDFontDescriptor();
        int flags = PDFontDescriptor.setFixedPitch(0); // Static reference to PDFontDescriptor
        descriptor.setFlags(flags);
        assertEquals(flags, descriptor.getFlags(), "Flags should be set and retrieved correctly");
        assertTrue(descriptor.isFixedPitch(), "isFixedPitch should be true");
    }
}