package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFField; // Corrected import for FDFField

public class FDFField_getClearWidgetFieldFlags_Test {

    @Test
    public void getClearWidgetFieldFlags_presentAndValidCOSInteger() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSInteger cosInteger = new COSInteger(123L, true); // Corrected constructor call
        dictionary.setItem(COSName.CLR_F, cosInteger);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer result = fdfField.getClearWidgetFieldFlags();

        // Assertions:
        assertEquals(123, result);
    }

    @Test
    public void getClearWidgetFieldFlags_notPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer result = fdfField.getClearWidgetFieldFlags();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getClearWidgetFieldFlags_presentButWrongType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString cosString = new COSString("not a number");
        dictionary.setItem(COSName.CLR_F, cosString);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls & Assertions:
        assertThrows(ClassCastException.class, () -> fdfField.getClearWidgetFieldFlags());
    }
}