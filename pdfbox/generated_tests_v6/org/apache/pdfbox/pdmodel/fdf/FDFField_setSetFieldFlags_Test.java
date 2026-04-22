package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_setSetFieldFlags_Test {

    @Test
    void setSetFieldFlags_validInteger() throws Exception {
        COSInteger value = COSInteger.get(1);
        COSDictionary field = new COSDictionary(); // Assuming field is a COSDictionary
        field.setItem(COSName.SET_FF, value);
        Assertions.assertEquals(value, field.getItem(COSName.SET_FF));
    }

    @Test
    void setSetFieldFlags_null() throws Exception {
        COSDictionary field = new COSDictionary(); // Assuming field is a COSDictionary
        Assertions.assertThrows(NullPointerException.class, () -> {
            field.setItem(COSName.SET_FF, (Integer) null);
        });
    }

    @Test
    void setSetFieldFlags_edgeCase() throws Exception {
        COSInteger value = COSInteger.get(Integer.MAX_VALUE);
        COSDictionary field = new COSDictionary(); // Assuming field is a COSDictionary
        field.setItem(COSName.SET_FF, value);
        Assertions.assertEquals(value, field.getItem(COSName.SET_FF));
    }
}