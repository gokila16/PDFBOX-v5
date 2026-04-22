package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDListBox_setTopIndex_Test {

    @Test
    public void setTopIndex_validValue() throws Exception {
        PDListBox instance = new PDListBox(/* PDAcroForm */null);
        Integer topIndex = 0;
        instance.setTopIndex(topIndex);
        Assertions.assertEquals(0, instance.getCOSObject().getInt(COSName.TI));
    }

    @Test
    public void setTopIndex_nullValue() throws Exception {
        PDListBox instance = new PDListBox(/* PDAcroForm */null);
        instance.setTopIndex((Integer) null);
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.TI));
    }

    @Test
    public void setTopIndex_negativeValue() throws Exception {
        PDListBox instance = new PDListBox(/* PDAcroForm */null);
        Integer topIndex = -1;
        instance.setTopIndex(topIndex);
        Assertions.assertEquals(-1, instance.getCOSObject().getInt(COSName.TI));
    }
}