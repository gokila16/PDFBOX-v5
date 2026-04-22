package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFontDescriptor_setFontStretch_Test {

    private PDFontDescriptor fontDescriptor;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new COSDictionary();
        fontDescriptor = new PDFontDescriptor(dictionary);
    }

    @Test
    void testSetFontStretch_WithValidStretch() {
        // Arrange
        String expectedFontStretch = "condensed";

        // Act
        fontDescriptor.setFontStretch(expectedFontStretch);

        // Assert
        COSName actualFontStretch = (COSName) dictionary.getItem(COSName.getPDFName(expectedFontStretch));
        assertEquals(COSName.getPDFName(expectedFontStretch), actualFontStretch, 
                     "The font stretch should be set correctly in the dictionary.");
    }

    @Test
    void testSetFontStretch_WithNullStretch() {
        // Act
        fontDescriptor.setFontStretch(null);

        // Assert
        COSName actualFontStretch = (COSName) dictionary.getItem(COSName.FONT_STRETCH);
        assertEquals(null, actualFontStretch, 
                     "The font stretch should be null when a null value is set.");
    }
}