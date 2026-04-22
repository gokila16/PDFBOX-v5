package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public class FDFField_setClearFieldFlags_Test {

    @Test
    public void setClearFieldFlagsWithNonNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer testValue = Integer.valueOf(123);

        // Method calls:
        fdfField.setClearFieldFlags(testValue);
        COSBase retrievedValue = fieldDictionary.getItem(COSName.CLR_FF);

        // Assertions:
        assertNotNull(retrievedValue);
        assertTrue(retrievedValue instanceof COSInteger);
        assertEquals(testValue.intValue(), ((COSInteger) retrievedValue).intValue());
    }

    @Test
    public void setClearFieldFlagsWithNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer testValue = null;

        // Method calls:
        fdfField.setClearFieldFlags(testValue);
        COSBase retrievedValue = fieldDictionary.getItem(COSName.CLR_FF);

        // Assertions:
        assertNull(retrievedValue);
    }
}