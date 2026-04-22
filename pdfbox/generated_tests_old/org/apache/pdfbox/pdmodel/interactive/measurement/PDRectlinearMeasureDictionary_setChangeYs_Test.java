package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDRectlinearMeasureDictionary_setChangeYs_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        measureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetChangeYs_SetsCorrectValues() {
        // Arrange
        PDNumberFormatDictionary changeY1 = new PDNumberFormatDictionary(5.0); // Assuming constructor exists
        PDNumberFormatDictionary changeY2 = new PDNumberFormatDictionary(10.0); // Assuming constructor exists
        
        PDNumberFormatDictionary[] changeYs = {changeY1, changeY2};

        // Act
        measureDictionary.setChangeYs(changeYs);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(changeY1.getCOSObject()); // Assuming getCOSObject() returns COSDictionary
        expectedArray.add(changeY2.getCOSObject()); // Assuming getCOSObject() returns COSDictionary
        
        assertEquals(expectedArray, measureDictionary.getCOSObject().getItem(COSName.Y));
    }
}