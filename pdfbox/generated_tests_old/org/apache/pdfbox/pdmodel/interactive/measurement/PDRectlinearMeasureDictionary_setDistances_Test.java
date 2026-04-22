package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PDRectlinearMeasureDictionary_setDistances_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        measureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetDistances_SetsCorrectDistances() {
        // Arrange
        PDNumberFormatDictionary distance1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary distance2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] distances = {distance1, distance2};

        // Act
        measureDictionary.setDistances(distances);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(distance1);
        expectedArray.add(distance2);
        
        // Verify that the COS object has the correct distances set
        COSArray actualArray = (COSArray) measureDictionary.getCOSObject().getItem(COSName.D);
        
        // Check if the actual array has the same size and contents as the expected array
        assertTrue(actualArray.size() == expectedArray.size(), "Size of COSArray does not match");
        
        for (int i = 0; i < expectedArray.size(); i++) {
            assertTrue(actualArray.get(i).equals(expectedArray.get(i)), "Element at index " + i + " does not match");
        }
    }
}