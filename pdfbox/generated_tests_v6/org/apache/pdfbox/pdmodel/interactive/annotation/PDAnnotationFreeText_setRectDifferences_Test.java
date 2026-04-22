package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationFreeText_setRectDifferences_Test {

    @Test
    public void happyPathSetRectDifferences() throws Exception {
        PDAnnotationFreeText instance = new PDAnnotationFreeText();
        float differenceLeft = 0.0f;
        float differenceTop = 0.0f;
        float differenceRight = 0.0f;
        float differenceBottom = 0.0f;
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSArray cosArray = (COSArray) instance.getCOSObject().getItem(COSName.RD);
        Assertions.assertEquals(0.0f, cosArray.toFloatArray()[0]);
    }

    @Test
    public void edgeCaseNegativeDifferences() throws Exception {
        PDAnnotationFreeText instance = new PDAnnotationFreeText();
        float differenceLeft = -1.0f;
        float differenceTop = -1.0f;
        float differenceRight = -1.0f;
        float differenceBottom = -1.0f;
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSArray cosArray = (COSArray) instance.getCOSObject().getItem(COSName.RD);
        Assertions.assertEquals(-1.0f, cosArray.toFloatArray()[0]);
    }

    @Test
    public void nullInputDifferences() throws Exception {
        PDAnnotationFreeText instance = new PDAnnotationFreeText();
        float differenceLeft = (Float) null;
        float differenceTop = (Float) null;
        float differenceRight = (Float) null;
        float differenceBottom = (Float) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom));
    }
}