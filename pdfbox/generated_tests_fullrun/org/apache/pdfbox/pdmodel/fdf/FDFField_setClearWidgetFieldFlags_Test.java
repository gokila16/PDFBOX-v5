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

public class FDFField_setClearWidgetFieldFlags_Test
{
    @Test
    void setClearWidgetFieldFlags_withNonNullInteger() throws Exception
    {
        // Setup:
        COSDictionary field = new COSDictionary();
        FDFField fdfField = new FDFField(field);
        Integer testValue = Integer.valueOf(123);

        // Method calls:
        fdfField.setClearWidgetFieldFlags(testValue);

        // Assertions:
        COSBase result = field.getItem(COSName.CLR_F);
        assertNotNull(result);
        assertTrue(result instanceof COSInteger);
        assertEquals(testValue.intValue(), ((COSInteger) result).intValue());
    }

    @Test
    void setClearWidgetFieldFlags_withNullInteger() throws Exception
    {
        // Setup:
        COSDictionary field = new COSDictionary();
        FDFField fdfField = new FDFField(field);
        Integer testValue = null;

        // Method calls:
        fdfField.setClearWidgetFieldFlags(testValue);

        // Assertions:
        COSBase result = field.getItem(COSName.CLR_F);
        assertNull(result);
    }
}