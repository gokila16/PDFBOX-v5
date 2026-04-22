package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFField_getWidgetFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        // Create a new COSDictionary to pass to the FDFField constructor
        COSDictionary dictionary = new COSDictionary();
        fdfField = new FDFField(dictionary);
    }

    @Test
    void testGetWidgetFieldFlags_WhenFieldFlagsPresent_ReturnsCorrectValue() {
        // Arrange
        int expectedFlags = 3; // Example flag value
        fdfField.getDictionary().setItem(COSName.F, COSInteger.get(expectedFlags));

        // Act
        Integer actualFlags = fdfField.getWidgetFieldFlags();

        // Assert
        assertEquals(expectedFlags, actualFlags, "The returned field flags should match the expected value.");
    }

    @Test
    void testGetWidgetFieldFlags_WhenFieldFlagsNotPresent_ReturnsNull() {
        // Arrange
        // No flags set

        // Act
        Integer actualFlags = fdfField.getWidgetFieldFlags();

        // Assert
        assertNull(actualFlags, "The returned field flags should be null when not present.");
    }
}