package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_getPanose_Test {

    private PDFontDescriptor fontDescriptor;

    @BeforeEach
    public void setUp() {
        fontDescriptor = new PDFontDescriptor();
    }

    @Test
    public void testGetPanose_WithValidPanoseData_ReturnsPDPanose() {
        // Arrange
        byte[] panoseBytes = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        COSDictionary styleDictionary = new COSDictionary();
        styleDictionary.setItem(COSName.PANOSE, new COSString(panoseBytes));
        fontDescriptor.setStyle(styleDictionary); // Set the style dictionary

        // Act
        PDPanose result = fontDescriptor.getPanose();

        // Assert
        assertNotNull(result, "Expected PDPanose object to be returned.");
    }

    @Test
    public void testGetPanose_WithNullStyle_ReturnsNull() {
        // Arrange
        fontDescriptor.setStyle(null); // Set the style to null

        // Act
        PDPanose result = fontDescriptor.getPanose();

        // Assert
        assertNull(result, "Expected null when style dictionary is not set.");
    }

    @Test
    public void testGetPanose_WithInsufficientPanoseData_ReturnsNull() {
        // Arrange
        byte[] insufficientPanoseBytes = new byte[] { 1, 2 }; // Less than PDPanose.LENGTH
        COSDictionary styleDictionary = new COSDictionary();
        styleDictionary.setItem(COSName.PANOSE, new COSString(insufficientPanoseBytes));
        fontDescriptor.setStyle(styleDictionary); // Set the style dictionary

        // Act
        PDPanose result = fontDescriptor.getPanose();

        // Assert
        assertNull(result, "Expected null when Panose data is insufficient.");
    }
}