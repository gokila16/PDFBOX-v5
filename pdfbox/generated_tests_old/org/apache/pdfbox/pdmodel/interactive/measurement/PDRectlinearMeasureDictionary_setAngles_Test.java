package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDRectlinearMeasureDictionary_setAngles_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        measureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetAngles_ShouldStoreAnglesCorrectly() {
        // Arrange
        PDNumberFormatDictionary angle1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary angle2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] angles = {angle1, angle2};

        // Act
        measureDictionary.setAngles(angles);

        // Assert
        COSArray storedArray = (COSArray) measureDictionary.getCOSObject().getItem(COSName.T);
        assertEquals(2, storedArray.size(), "The number of angles stored should be 2.");
        
        // Check if the stored items are instances of COSDictionary
        assertEquals(COSDictionary.class, storedArray.get(0).getClass(), "The first stored angle should be a COSDictionary.");
        assertEquals(COSDictionary.class, storedArray.get(1).getClass(), "The second stored angle should be a COSDictionary.");

        // Assuming that PDNumberFormatDictionary can be converted to COSDictionary for comparison
        assertEquals(angle1.getCOSObject(), storedArray.get(0), "The first angle should match angle1.");
        assertEquals(angle2.getCOSObject(), storedArray.get(1), "The second angle should match angle2.");
    }
}