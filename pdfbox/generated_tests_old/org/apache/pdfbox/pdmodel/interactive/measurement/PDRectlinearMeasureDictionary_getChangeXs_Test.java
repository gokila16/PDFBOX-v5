package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDRectlinearMeasureDictionary_getChangeXs_Test {

    private PDRectlinearMeasureDictionary pdRectlinearMeasureDictionary;

    @BeforeEach
    void setUp() {
        pdRectlinearMeasureDictionary = new PDRectlinearMeasureDictionary();
        // Assuming the constructor initializes the object properly.
    }

    @Test
    void testGetChangeXs_ReturnsNotNull() {
        // Call the method to get the changeXs
        PDNumberFormatDictionary[] result = pdRectlinearMeasureDictionary.getChangeXs();
        
        // Verify that the result is not null
        assertNotNull(result, "The result should not be null.");
    }
}