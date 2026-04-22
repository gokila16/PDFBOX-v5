package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDBorderStyleDictionary_getDashStyle_Test {

    private PDBorderStyleDictionary borderStyleDictionary;

    @BeforeEach
    void setUp() {
        // Create a new PDBorderStyleDictionary instance for testing
        borderStyleDictionary = new PDBorderStyleDictionary();
    }

    @Test
    void testGetDashStyle_WhenDashStyleIsNotSet_ShouldReturnDefaultDashStyle() {
        // Act
        COSArray dashArray = borderStyleDictionary.getCOSObject().getCOSArray(COSName.get("D"));

        // Assert
        // The default dash style should be initialized with a COSArray containing a single COSInteger with value 3
        COSArray expectedDashArray = new COSArray();
        expectedDashArray.add(COSInteger.get(3)); // Use COSInteger.get(3) instead of COSInteger.THREE
        
        assertEquals(expectedDashArray, dashArray, "The dash style should be initialized to the default value of [3].");
    }

    @Test
    void testGetDashStyle_WhenDashStyleIsSet_ShouldReturnCustomDashStyle() {
        // Arrange
        COSArray customDashArray = new COSArray();
        customDashArray.add(COSInteger.get(1));
        customDashArray.add(COSInteger.get(2));
        borderStyleDictionary.getCOSObject().setItem(COSName.get("D"), customDashArray); // Use COSName.get("D")

        // Act
        COSArray dashArray = borderStyleDictionary.getCOSObject().getCOSArray(COSName.get("D"));

        // Assert
        assertEquals(customDashArray, dashArray, "The dash style should match the custom value set.");
    }
}