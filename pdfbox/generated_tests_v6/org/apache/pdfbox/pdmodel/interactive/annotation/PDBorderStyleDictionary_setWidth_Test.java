package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDBorderStyleDictionary_setWidth_Test {

    @Test
    public void setWidth_happyPath_integerValue() throws IOException {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        instance.setWidth(2.0f);
        Assertions.assertEquals(2, instance.getCOSObject().getInt(COSName.W));
    }

    @Test
    public void setWidth_happyPath_floatValue() throws IOException {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        instance.setWidth(2.5f);
        Assertions.assertEquals(2.5f, instance.getCOSObject().getFloat(COSName.W));
    }

    @Test
    public void setWidth_nullInput() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setWidth((Float) null));
    }
}