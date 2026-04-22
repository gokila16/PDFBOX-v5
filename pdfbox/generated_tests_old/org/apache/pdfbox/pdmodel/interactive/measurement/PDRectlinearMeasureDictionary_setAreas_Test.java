package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDRectlinearMeasureDictionary_setAreas_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        measureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetAreas_SetsCorrectAreas() {
        // Arrange
        PDNumberFormatDictionary area1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary area2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] areas = {area1, area2};

        // Act
        measureDictionary.setAreas(areas);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(area1.getCOSObject()); // Assuming getCOSObject() returns COSBase
        expectedArray.add(area2.getCOSObject()); // Assuming getCOSObject() returns COSBase
        COSArray actualArray = (COSArray) measureDictionary.getCOSObject().getItem(COSName.A);

        // Check if the sizes are equal
        assertEquals(expectedArray.size(), actualArray.size());

        // Check if the contents are equal
        for (int i = 0; i < expectedArray.size(); i++) {
            assertTrue(expectedArray.get(i).equals(actualArray.get(i)), 
                "Element at index " + i + " does not match.");
        }
    }
}