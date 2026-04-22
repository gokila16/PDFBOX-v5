package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFField;

public class FDFField_setFieldFlags_Test {

    @Test
    void setFieldFlagsWithNonNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer testFlags = Integer.valueOf(123);

        // Method calls:
        fdfField.setFieldFlags(testFlags);

        // Assertions:
        COSBase result = fieldDictionary.getItem(COSName.FF);
        assertNotNull(result);
        assertTrue(result instanceof COSInteger);
        assertEquals(123, ((COSInteger) result).intValue());
    }

    @Test
    void setFieldFlagsWithNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer testFlags = null;

        // Method calls:
        fdfField.setFieldFlags(testFlags);

        // Assertions:
        COSBase result = fieldDictionary.getItem(COSName.FF);
        assertNull(result);
    }
}