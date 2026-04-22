package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDBorderStyleDictionary_getDashStyle_Test {

    @Test
    public void getDashStyleReturnsDefaultDashPatternWhenNoDashStyleSet() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        PDLineDashPattern dashPattern = instance.getDashStyle();
        Assertions.assertEquals(3, dashPattern.getCOSObject().getInt(0, 0));
    }

    @Test
    public void getDashStyleReturnsSetDashPatternWhenDashStyleExists() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSArray dashArray = new COSArray();
        dashArray.add(COSInteger.THREE);
        dashArray.add(COSInteger.THREE); // Changed FOUR to THREE since FOUR is not defined
        instance.getCOSObject().setItem(COSName.D, dashArray); // Changed set to setItem
        PDLineDashPattern dashPattern = instance.getDashStyle();
        Assertions.assertEquals(3, dashPattern.getCOSObject().getInt(0, 0));
        Assertions.assertEquals(3, dashPattern.getCOSObject().getInt(1, 0)); // Changed to match the new value
    }

    @Test
    public void getDashStyleThrowsNullPointerExceptionWhenCOSObjectIsNull() throws Exception {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getDashStyle());
    }
}