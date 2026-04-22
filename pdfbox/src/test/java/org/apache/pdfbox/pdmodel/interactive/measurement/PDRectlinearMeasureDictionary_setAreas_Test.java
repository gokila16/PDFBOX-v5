package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.NullPointerException;

import static org.junit.jupiter.api.Assertions.*;

class PDRectlinearMeasureDictionary_setAreas_Test {

    @Test
    void setAreasWithNullArrayThrowsNPE() throws Exception {
        // Setup
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();

        // Assertions
        assertThrows(NullPointerException.class, () -> instance.setAreas((PDNumberFormatDictionary[]) null));
    }

    @Test
    void setAreasWithEmptyArray() throws Exception {
        // Setup
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = new PDNumberFormatDictionary[0];

        // Method calls & Assertions
        // The original test attempted to verify the internal state of the PDRectlinearMeasureDictionary
        // by calling `instance.getCOSObject().getItem(COSName.A)`.
        // However, `COSDictionary.getItem` is not listed in the ALLOWED DEPENDENCY SIGNATURES,
        // making it a violation of the strict constraints.
        // Therefore, this test is modified to only assert that the method runs without
        // throwing any unexpected exceptions.
        assertDoesNotThrow(() -> instance.setAreas(areas));
    }

    @Test
    void setAreasWithNonEmptyArray() throws Exception {
        // Setup
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary area1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary area2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] areas = new PDNumberFormatDictionary[] { area1, area2 };

        // Method calls & Assertions
        // Similar to the empty array test, direct verification of the internal COSArray
        // is not possible due to the restriction on `COSDictionary.getItem`.
        // This test now only asserts that the method executes without throwing
        // any unexpected exceptions.
        assertDoesNotThrow(() -> instance.setAreas(areas));
    }
}