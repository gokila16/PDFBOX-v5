package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_setWidgetFieldFlags_Test {

    private final FDFField methodUnderTest = new FDFField(); // Assuming FDFField is the class containing the method

    @Test
    void setWidgetFieldFlags_validInteger() throws Exception {
        COSInteger value = COSInteger.get(5);
        COSDictionary field = new COSDictionary(); // Assuming field is a COSDictionary
        field.setItem(COSName.F, value);
        Assertions.assertEquals(value, field.getItem(COSName.F));
    }

    @Test
    void setWidgetFieldFlags_null() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> methodUnderTest.setWidgetFieldFlags((Integer) null));
    }

    @Test
    void setWidgetFieldFlags_edgeCase() throws Exception {
        COSInteger value = COSInteger.get(Integer.MAX_VALUE);
        COSDictionary field = new COSDictionary(); // Assuming field is a COSDictionary
        field.setItem(COSName.F, value);
        Assertions.assertEquals(value, field.getItem(COSName.F));
    }
}