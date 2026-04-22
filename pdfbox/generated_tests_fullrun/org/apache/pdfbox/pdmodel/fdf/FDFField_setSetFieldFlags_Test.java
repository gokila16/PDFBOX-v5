package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFField;

public class FDFField_setSetFieldFlags_Test {

    @Test
    public void setSetFieldFlagsWithNonNullValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);
        Integer testValue = 12345;

        // Method calls:
        fdfField.setSetFieldFlags(testValue);

        // Assertions:
        COSBase result = dictionary.getItem(COSName.SET_FF);
        assertNotNull(result);
        assertTrue(result instanceof COSInteger);
        assertEquals(testValue.longValue(), ((COSInteger) result).longValue());
    }

    @Test
    public void setSetFieldFlagsWithNullValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);
        Integer testValue = null;

        // Method calls:
        fdfField.setSetFieldFlags(testValue);

        // Assertions:
        COSBase result = dictionary.getItem(COSName.SET_FF);
        assertNull(result);
    }
}