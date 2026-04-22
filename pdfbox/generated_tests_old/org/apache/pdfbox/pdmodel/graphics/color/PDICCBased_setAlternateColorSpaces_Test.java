package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB; // Using a concrete subclass
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDICCBased_setAlternateColorSpaces_Test {

    private PDICCBased pdiccBased;

    @BeforeEach
    void setUp() {
        // Create a PDDocument instance to pass to the PDICCBased constructor
        PDDocument document = new PDDocument();
        pdiccBased = new PDICCBased(document); // Use the constructor that takes PDDocument
    }

    @Test
    void testSetAlternateColorSpaces_WithValidList() {
        // Arrange
        PDColorSpace colorSpace1 = PDDeviceRGB.INSTANCE; // Use the singleton instance
        PDColorSpace colorSpace2 = PDDeviceRGB.INSTANCE; // Use the singleton instance
        List<PDColorSpace> alternateColorSpaces = Arrays.asList(colorSpace1, colorSpace2);

        // Act
        pdiccBased.setAlternateColorSpaces(alternateColorSpaces);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(colorSpace1.getCOSObject()); // Assuming getCOSObject() returns a COSBase
        expectedArray.add(colorSpace2.getCOSObject()); // Assuming getCOSObject() returns a COSBase
        assertEquals(expectedArray, pdiccBased.getCOSObject().getItem(COSName.ALTERNATE));
    }

    @Test
    void testSetAlternateColorSpaces_WithNullList() {
        // Act
        pdiccBased.setAlternateColorSpaces(null);

        // Assert
        assertEquals(null, pdiccBased.getCOSObject().getItem(COSName.ALTERNATE));
    }
}