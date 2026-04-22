package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_getWidgetFieldFlags_Test {

    @Test
    void happyPathTest() throws Exception {
        COSNumber cosNumber = COSNumber.get("123");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.F, cosNumber);
        FDFField fdfField = new FDFField(dictionary); // This line is ambiguous
        Integer f = fdfField.getWidgetFieldFlags();
        Assertions.assertEquals(Integer.valueOf(123), f);
    }

    @Test
    void nullFieldFlagsTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary); // This line is ambiguous
        Integer f = fdfField.getWidgetFieldFlags();
        Assertions.assertNull(f);
    }

    @Test
    void nullDictionaryTest() throws Exception {
        FDFField fdfField = new FDFField((COSDictionary) null); // Cast to resolve ambiguity
        Assertions.assertThrows(NullPointerException.class, () -> fdfField.getWidgetFieldFlags());
    }
}