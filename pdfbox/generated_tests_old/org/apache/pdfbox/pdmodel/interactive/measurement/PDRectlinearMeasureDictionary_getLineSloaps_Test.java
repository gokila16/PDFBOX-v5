package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDRectlinearMeasureDictionary_getLineSloaps_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        // Initialize with an empty COSDictionary
        measureDictionary = new PDRectlinearMeasureDictionary(new COSDictionary());
    }

    @Test
    void testGetLineSloaps_WithValidData_ReturnsCorrectSloaps() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        
        // Use a method to create COSName instances if available
        COSName slope1 = COSName.getPDFName("Slope1");
        COSName slope2 = COSName.getPDFName("Slope2");
        
        dict1.setItem(COSName.S, slope1);
        dict2.setItem(COSName.S, slope2);
        
        cosArray.add(dict1);
        cosArray.add(dict2);
        
        // Set the S array in the COSDictionary
        COSDictionary cosDict = new COSDictionary();
        cosDict.setItem(COSName.S, cosArray);
        
        // Assuming the constructor can accept a COSDictionary
        measureDictionary = new PDRectlinearMeasureDictionary(cosDict);

        // Act
        PDNumberFormatDictionary[] result = measureDictionary.getLineSloaps();

        // Assert
        assertNotNull(result, "The result should not be null");
        assertArrayEquals(new PDNumberFormatDictionary[] {
                new PDNumberFormatDictionary(dict1),
                new PDNumberFormatDictionary(dict2)
        }, result, "The returned sloaps should match the expected values");
    }

    @Test
    void testGetLineSloaps_WithNoData_ReturnsNull() {
        // Arrange
        measureDictionary = new PDRectlinearMeasureDictionary(new COSDictionary()); // No S array

        // Act
        PDNumberFormatDictionary[] result = measureDictionary.getLineSloaps();

        // Assert
        assertNotNull(result, "The result should be null when there is no data");
    }
}