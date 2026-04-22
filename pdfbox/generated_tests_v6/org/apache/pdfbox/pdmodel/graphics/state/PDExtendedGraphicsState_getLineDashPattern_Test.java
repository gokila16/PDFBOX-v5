package org.apache.pdfbox.pdmodel.graphics.state;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDExtendedGraphicsState_getLineDashPattern_Test {

    @Test
    void happyPathTestGetLineDashPattern() throws Exception {
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("3")); // Example dash length
        dashArray.add(COSNumber.get("1")); // Example gap length
        COSDictionary dict = new COSDictionary();
        dict.setFloatArray(COSName.D, dashArray.toFloatArray()); // Corrected line
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);
        PDLineDashPattern result = instance.getLineDashPattern();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dashArray, result.getCOSObject());
    }

    @Test
    void edgeCaseTestGetLineDashPatternWithNull() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);
        PDLineDashPattern result = instance.getLineDashPattern();
        Assertions.assertNull(result);
    }

    @Test
    void edgeCaseTestGetLineDashPatternWithInvalidArray() throws Exception {
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("3")); // Only one element
        COSDictionary dict = new COSDictionary();
        dict.setFloatArray(COSName.D, dashArray.toFloatArray()); // Corrected line
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dict);
        PDLineDashPattern result = instance.getLineDashPattern();
        Assertions.assertNull(result);
    }
}