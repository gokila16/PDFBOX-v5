package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_getFieldFlags_Test {

    private FDFField instance;

    @Test
    void happyPathGetFieldFlags() throws Exception {
        COSNumber ff = COSNumber.get("1"); // Assuming "1" is a valid flag value
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.FF, ff);
        instance = new FDFField(fieldDictionary); // Assuming FDFField constructor takes a COSDictionary
        Integer retval = instance.getFieldFlags();
        Assertions.assertEquals(1, retval);
    }

    @Test
    void nullFieldFlags() throws Exception {
        COSDictionary fieldDictionary = new COSDictionary();
        instance = new FDFField(fieldDictionary); // Assuming FDFField constructor takes a COSDictionary
        Integer retval = instance.getFieldFlags();
        Assertions.assertNull(retval);
    }

    @Test
    void exceptionOnNullFieldDictionary() throws Exception {
        instance = new FDFField((COSDictionary) null); // Assuming FDFField constructor takes a COSDictionary
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFieldFlags());
    }
}