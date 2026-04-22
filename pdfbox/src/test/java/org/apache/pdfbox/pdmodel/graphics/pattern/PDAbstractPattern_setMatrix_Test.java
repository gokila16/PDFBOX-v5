package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern;

public class PDAbstractPattern_setMatrix_Test {

    @Test
    public void setMatrixWithValidTransform() throws Exception {
        // Setup:
        PDAbstractPattern instance = new PDShadingPattern();
        AffineTransform transform = new AffineTransform(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);
        double[] expectedDoubles = new double[6];
        transform.getMatrix(expectedDoubles);

        // Method calls:
        instance.setMatrix(transform);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase matrixBase = cosObject.getItem(COSName.MATRIX);
        COSArray actualMatrix = (COSArray) matrixBase;
        float[] actualFloats = actualMatrix.toFloatArray();

        // Assertions:
        Assertions.assertNotNull(matrixBase);
        Assertions.assertTrue(matrixBase instanceof COSArray);
        Assertions.assertEquals(6, actualFloats.length);
        for (int i = 0; i < 6; i++) {
            Assertions.assertEquals((float) expectedDoubles[i], actualFloats[i], 0.0001f);
        }
    }

    @Test
    public void setMatrixWithNullTransformThrowsNullPointerException() throws Exception {
        // Setup:
        PDAbstractPattern instance = new PDShadingPattern();
        AffineTransform transform = null;

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(transform));
    }
}