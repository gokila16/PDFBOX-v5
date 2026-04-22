package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationCaret_setRectDifferences_Test {

    @Test
    public void setRectDifferences_happyPath() throws Exception {
        PDAnnotationCaret instance = new PDAnnotationCaret(); // This line needs to be corrected
        float differenceLeft = 1.0f;
        float differenceTop = 2.0f;
        float differenceRight = 3.0f;
        float differenceBottom = 4.0f;
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSArray expectedMargins = new COSArray();
        expectedMargins.add(new COSFloat(differenceLeft));
        expectedMargins.add(new COSFloat(differenceTop));
        expectedMargins.add(new COSFloat(differenceRight));
        expectedMargins.add(new COSFloat(differenceBottom));
        Assertions.assertEquals(expectedMargins.toFloatArray(), instance.getCOSObject().getItem(COSName.RD).toFloatArray());
    }

    @Test
    public void setRectDifferences_zeroValues() throws Exception {
        PDAnnotationCaret instance = new PDAnnotationCaret(); // This line needs to be corrected
        float differenceLeft = 0.0f;
        float differenceTop = 0.0f;
        float differenceRight = 0.0f;
        float differenceBottom = 0.0f;
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSArray expectedMargins = new COSArray();
        expectedMargins.add(new COSFloat(differenceLeft));
        expectedMargins.add(new COSFloat(differenceTop));
        expectedMargins.add(new COSFloat(differenceRight));
        expectedMargins.add(new COSFloat(differenceBottom));
        Assertions.assertEquals(expectedMargins.toFloatArray(), instance.getCOSObject().getItem(COSName.RD).toFloatArray());
    }

    @Test
    public void setRectDifferences_negativeValues() throws Exception {
        PDAnnotationCaret instance = new PDAnnotationCaret(); // This line needs to be corrected
        float differenceLeft = -1.0f;
        float differenceTop = -2.0f;
        float differenceRight = -3.0f;
        float differenceBottom = -4.0f;
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSArray expectedMargins = new COSArray();
        expectedMargins.add(new COSFloat(differenceLeft));
        expectedMargins.add(new COSFloat(differenceTop));
        expectedMargins.add(new COSFloat(differenceRight));
        expectedMargins.add(new COSFloat(differenceBottom));
        Assertions.assertEquals(expectedMargins.toFloatArray(), instance.getCOSObject().getItem(COSName.RD).toFloatArray());
    }
}