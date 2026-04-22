package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFField_getClearFieldFlags_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSNumber ff = COSNumber.get("5");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.CLR_FF, ff);
        FDFField field = new FDFField(dictionary);
        Integer retval = field.getClearFieldFlags();
        Assertions.assertEquals(5, retval);
    }

    @Test
    public void nullReturnTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        FDFField field = new FDFField(dictionary);
        Integer retval = field.getClearFieldFlags();
        Assertions.assertNull(retval);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            FDFField field = null;
            field.getClearFieldFlags();
        });
    }
}