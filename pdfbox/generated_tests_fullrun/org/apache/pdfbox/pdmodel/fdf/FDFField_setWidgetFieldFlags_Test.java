package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public class FDFField_setWidgetFieldFlags_Test {

    @Test
    void setWidgetFieldFlags_nonNullInteger_setsFieldFlags() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = 123;

        // Method calls:
        fdfField.setWidgetFieldFlags(flags);

        // Assertions:
        COSBase result = fieldDictionary.getItem(COSName.F);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSInteger);
        Assertions.assertEquals(123, ((COSInteger) result).intValue());
    }

    @Test
    void setWidgetFieldFlags_nullInteger_removesFieldFlags() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = null;

        // Method calls:
        fdfField.setWidgetFieldFlags(flags);

        // Assertions:
        COSBase result = fieldDictionary.getItem(COSName.F);
        Assertions.assertNull(result);
    }
}