package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.cos.COSBase; // Added for COSBase type in assertion

public class FDFField_setSetWidgetFieldFlags_Test {

    @Test
    public void setSetWidgetFieldFlags_withNonNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = Integer.valueOf(123);
        // Method calls:
        fdfField.setSetWidgetFieldFlags(flags);
        // Assertions:
        COSBase actualValue = fieldDictionary.getItem(COSName.SET_F);
        assertEquals(COSInteger.get(123), actualValue);
    }

    @Test
    public void setSetWidgetFieldFlags_withNullInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = null;
        // Method calls:
        fdfField.setSetWidgetFieldFlags(flags);
        // Assertions:
        COSBase actualValue = fieldDictionary.getItem(COSName.SET_F);
        assertNull(actualValue);
    }

    @Test
    public void setSetWidgetFieldFlags_withZeroInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = Integer.valueOf(0);
        // Method calls:
        fdfField.setSetWidgetFieldFlags(flags);
        // Assertions:
        COSBase actualValue = fieldDictionary.getItem(COSName.SET_F);
        assertEquals(COSInteger.get(0), actualValue);
    }

    @Test
    public void setSetWidgetFieldFlags_withNegativeInteger() throws Exception {
        // Setup:
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField fdfField = new FDFField(fieldDictionary);
        Integer flags = Integer.valueOf(-10);
        // Method calls:
        fdfField.setSetWidgetFieldFlags(flags);
        // Assertions:
        COSBase actualValue = fieldDictionary.getItem(COSName.SET_F);
        assertEquals(COSInteger.get(-10), actualValue);
    }
}