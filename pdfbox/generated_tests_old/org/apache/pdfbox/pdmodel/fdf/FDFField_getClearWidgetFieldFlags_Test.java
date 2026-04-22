package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSDictionary; // Use COSDictionary instead
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFField_getClearWidgetFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        // Create a new FDFField with a COSDictionary
        COSDictionary cosDictionary = new COSDictionary();
        fdfField = new FDFField(cosDictionary); // Use COSDictionary
    }

    @Test
    void testGetClearWidgetFieldFlags_WhenClrFIsPresent_ShouldReturnCorrectValue() {
        // Arrange
        long expectedFlags = 5L; // Use long for COSInteger
        fdfField.getCOSObject().setItem(COSName.CLR_F, new COSInteger(expectedFlags)); // Use getCOSObject() to access COSDictionary

        // Act
        Integer actualFlags = fdfField.getClearWidgetFieldFlags();

        // Assert
        assertEquals(expectedFlags, actualFlags, "The returned flags should match the expected value.");
    }

    @Test
    void testGetClearWidgetFieldFlags_WhenClrFIsAbsent_ShouldReturnNull() {
        // Arrange
        // No CLR_F entry is set

        // Act
        Integer actualFlags = fdfField.getClearWidgetFieldFlags();

        // Assert
        assertNull(actualFlags, "The returned flags should be null when CLR_F is absent.");
    }
}