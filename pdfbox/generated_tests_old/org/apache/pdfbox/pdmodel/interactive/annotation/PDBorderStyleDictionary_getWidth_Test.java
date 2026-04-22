package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDBorderStyleDictionary_getWidth_Test {

    private PDBorderStyleDictionary borderStyleDictionary;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary to simulate the behavior of the getCOSObject method
        COSDictionary mockCOSDictionary = mock(COSDictionary.class);
        borderStyleDictionary = new PDBorderStyleDictionary(mockCOSDictionary);
    }

    @Test
    void testGetWidth_WhenWidthIsNotCOSName_ShouldReturnCorrectWidth() {
        // Arrange: Set up the mock to return a COSBase that represents a float value for COSName.W
        COSNumber mockWidth = mock(COSNumber.class);
        when(borderStyleDictionary.getCOSObject().getDictionaryObject(COSName.W)).thenReturn(mockWidth);
        when(mockWidth.floatValue()).thenReturn(2.5f); // Use floatValue() instead of getFloat()

        // Act: Call the method under test
        float actualWidth = borderStyleDictionary.getWidth();

        // Assert: Verify that the returned width is as expected
        assertEquals(2.5f, actualWidth, "The width should be 2.5 points.");
    }

    @Test
    void testGetWidth_WhenWidthIsCOSName_ShouldReturnZero() {
        // Arrange: Set up the mock to return a COSName for COSName.W
        when(borderStyleDictionary.getCOSObject().getDictionaryObject(COSName.W)).thenReturn(COSName.W);

        // Act: Call the method under test
        float actualWidth = borderStyleDictionary.getWidth();

        // Assert: Verify that the returned width is zero
        assertEquals(0f, actualWidth, "The width should be 0 points when COSName is returned.");
    }

    @Test
    void testGetWidth_WhenWidthIsNotSet_ShouldReturnDefaultWidth() {
        // Arrange: Set up the mock to return null for COSName.W
        when(borderStyleDictionary.getCOSObject().getDictionaryObject(COSName.W)).thenReturn(null);

        // Act: Call the method under test
        float actualWidth = borderStyleDictionary.getWidth();

        // Assert: Verify that the returned width is the default value of 1
        assertEquals(1f, actualWidth, "The width should default to 1 point when not set.");
    }
}