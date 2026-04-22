package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_getSetWidgetFieldFlags_Test {

    @Test
    void testGetSetWidgetFieldFlagsHappyPath() throws Exception {
        COSNumber ff = COSNumber.get("5");
        COSDictionary fieldDictionary = new COSDictionary();
        fieldDictionary.setItem(COSName.SET_F, ff);
        FDFField field = new FDFField(fieldDictionary); // Ambiguous constructor reference
        Integer result = field.getSetWidgetFieldFlags();
        Assertions.assertEquals(5, result);
    }

    @Test
    void testGetSetWidgetFieldFlagsNull() throws Exception {
        COSDictionary fieldDictionary = new COSDictionary();
        FDFField field = new FDFField(fieldDictionary); // Ambiguous constructor reference
        Integer result = field.getSetWidgetFieldFlags();
        Assertions.assertNull(result);
    }

    @Test
    void testGetSetWidgetFieldFlagsWithNullField() throws Exception {
        FDFField field = new FDFField((COSDictionary) null); // Cast null to avoid ambiguity
        Assertions.assertThrows(NullPointerException.class, () -> field.getSetWidgetFieldFlags());
    }
}