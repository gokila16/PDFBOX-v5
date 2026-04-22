package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber; // Added import for COSNumber
import org.apache.pdfbox.pdmodel.fdf.FDFField; // Corrected import path for FDFField

public class FDFField_getSetFieldFlags_Test {

    @Test
    void getSetFieldFlagsReturnsValueWhenPresent() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        COSNumber cosNumber = COSNumber.get("123"); // Corrected to use public factory method
        fieldDictionary.setItem(COSName.SET_FF, cosNumber);
        FDFField fdfField = new FDFField(fieldDictionary);

        // Method calls:
        Integer result = fdfField.getSetFieldFlags();

        // Assertions:
        assertEquals(123, result);
    }

    @Test
    void getSetFieldFlagsReturnsNullWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);

        // Method calls:
        Integer result = fdfField.getSetFieldFlags();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getSetFieldFlagsReturnsNullWhenNotCOSNumber() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        // Using COSName as an example of a non-COSNumber object
        fieldDictionary.setItem(COSName.SET_FF, COSName.A);
        FDFField fdfField = new FDFField(fieldDictionary);

        // Method calls:
        Integer result = fdfField.getSetFieldFlags();

        // Assertions:
        assertNull(result);
    }
}