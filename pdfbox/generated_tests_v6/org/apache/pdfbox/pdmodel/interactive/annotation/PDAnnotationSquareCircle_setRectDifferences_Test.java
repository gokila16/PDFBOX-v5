package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationSquareCircle_setRectDifferences_Test {

    @Test
    public void setRectDifferences_happyPath() throws Exception {
        PDAnnotationSquareCircle instance = new PDAnnotationSquareCircleImpl(); // Use a concrete implementation
        instance.setRectDifferences(0.0f, 0.0f, 0.0f, 0.0f);
        Assertions.assertEquals(0.0f, instance.getRectDifferences()[0]);
        Assertions.assertEquals(0.0f, instance.getRectDifferences()[1]);
        Assertions.assertEquals(0.0f, instance.getRectDifferences()[2]);
        Assertions.assertEquals(0.0f, instance.getRectDifferences()[3]);
    }

    @Test
    public void setRectDifferences_edgeCase() throws Exception {
        PDAnnotationSquareCircle instance = new PDAnnotationSquareCircleImpl(); // Use a concrete implementation
        instance.setRectDifferences(-1.0f, -1.0f, -1.0f, -1.0f);
        Assertions.assertEquals(-1.0f, instance.getRectDifferences()[0]);
        Assertions.assertEquals(-1.0f, instance.getRectDifferences()[1]);
        Assertions.assertEquals(-1.0f, instance.getRectDifferences()[2]);
        Assertions.assertEquals(-1.0f, instance.getRectDifferences()[3]);
    }

    @Test
    public void setRectDifferences_nullInput() throws Exception {
        PDAnnotationSquareCircle instance = new PDAnnotationSquareCircleImpl(); // Use a concrete implementation
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRectDifferences((Float) null, (Float) null, (Float) null, (Float) null));
    }
}