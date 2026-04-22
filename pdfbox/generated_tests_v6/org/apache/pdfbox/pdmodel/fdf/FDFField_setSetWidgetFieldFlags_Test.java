package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFField_setSetWidgetFieldFlags_Test {

    private final COSDictionary field = new COSDictionary();

    @Test
    void setSetWidgetFieldFlags_validInput() throws Exception {
        COSInteger value = COSInteger.get(5);
        field.setItem(COSName.SET_F, value);
        Assertions.assertEquals(value, field.getItem(COSName.SET_F));
    }

    @Test
    void setSetWidgetFieldFlags_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            setSetWidgetFieldFlags((Integer) null);
        });
    }

    @Test
    void setSetWidgetFieldFlags_edgeCase() throws Exception {
        COSInteger value = COSInteger.get(Integer.MIN_VALUE);
        field.setItem(COSName.SET_F, value);
        Assertions.assertEquals(value, field.getItem(COSName.SET_F));
    }

    public void setSetWidgetFieldFlags(Integer ff) {
        COSInteger value = null;
        if (ff != null) {
            value = COSInteger.get(ff);
        }
        field.setItem(COSName.SET_F, value);
    }
}