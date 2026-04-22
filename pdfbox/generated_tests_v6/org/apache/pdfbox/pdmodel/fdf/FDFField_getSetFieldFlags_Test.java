package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.interactive.form.PDFieldFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_getSetFieldFlags_Test {

    @Test
    void happyPathTest() throws Exception {
        COSNumber ff = COSNumber.get("123"); // Assuming "123" is a valid number for testing
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.SET_FF, ff);
        PDField fdfField = PDFieldFactory.createField(fieldDictionary); // Use factory method to create PDField
        Assertions.assertEquals(123, fdfField.getSetFieldFlags());
    }

    @Test
    void nullFieldFlagsTest() throws Exception {
        COSDictionary fieldDictionary = new COSDictionary();
        PDField fdfField = PDFieldFactory.createField(fieldDictionary); // Use factory method to create PDField
        Assertions.assertNull(fdfField.getSetFieldFlags());
    }

    @Test
    void expectedNullPointerExceptionTest() throws Exception {
        PDField fdfField = PDFieldFactory.createField(null); // Use factory method to create PDField
        Assertions.assertThrows(NullPointerException.class, () -> fdfField.getSetFieldFlags());
    }
}