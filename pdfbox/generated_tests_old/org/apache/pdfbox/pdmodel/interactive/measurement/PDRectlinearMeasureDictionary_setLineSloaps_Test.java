package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDRectlinearMeasureDictionary_setLineSloaps_Test {

    private PDRectlinearMeasureDictionary rectlinearMeasureDictionary;

    @BeforeEach
    void setUp() {
        rectlinearMeasureDictionary = new PDRectlinearMeasureDictionary();
    }

    @Test
    void testSetLineSloaps_updatesCOSObjectWithCorrectValues() {
        // Arrange
        PDNumberFormatDictionary lineSloap1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary lineSloap2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] lineSloaps = {lineSloap1, lineSloap2};

        // Act
        rectlinearMeasureDictionary.setLineSloaps(lineSloaps);

        // Assert
        COSArray actualArray = (COSArray) rectlinearMeasureDictionary.getCOSObject().getItem(COSName.S);
        
        // Verify that the COSObject contains the expected array
        assertEquals(2, actualArray.size());
        assertTrue(actualArray.get(0).equals(lineSloap1.getCOSObject()), "First line slope does not match");
        assertTrue(actualArray.get(1).equals(lineSloap2.getCOSObject()), "Second line slope does not match");
    }
}