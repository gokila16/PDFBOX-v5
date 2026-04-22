package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDRectlinearMeasureDictionary_setChangeXs_Test {

    private PDRectlinearMeasureDictionary measureDictionary;

    @BeforeEach
    void setUp() {
        measureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetChangeXs_SetsCorrectValues() {
        // Arrange
        PDNumberFormatDictionary changeX1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary changeX2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] changeXs = {changeX1, changeX2};

        // Act
        measureDictionary.setChangeXs(changeXs);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(changeX1);
        expectedArray.add(changeX2);
        
        // Verify that the COS object contains the expected array
        COSArray actualArray = (COSArray) measureDictionary.getCOSObject().getItem(COSName.X);
        
        // Compare the sizes of the arrays
        assertEquals(expectedArray.size(), actualArray.size(), "The sizes of the COSArray do not match.");
        
        // Compare the contents of the arrays
        for (int i = 0; i < expectedArray.size(); i++) {
            assertEquals(expectedArray.get(i), actualArray.get(i), "The COSArray contents do not match at index " + i);
        }
    }
}