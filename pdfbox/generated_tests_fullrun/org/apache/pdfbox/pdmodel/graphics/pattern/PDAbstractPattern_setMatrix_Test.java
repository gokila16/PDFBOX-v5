package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern; // Corrected import path

class PDAbstractPattern_setMatrix_Test {

    @Test
    void setMatrix_validTransform_matrixSetCorrectly() throws Exception {
        // Setup:
        PDAbstractPattern instance = new PDShadingPattern();
        AffineTransform transform = new AffineTransform();
        transform.translate(10.0, 20.0);
        transform.rotate(Math.PI / 2.0);
        transform.scale(2.0, 3.0);

        // Method calls:
        instance.setMatrix(transform);

        // Assertions:
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray actualMatrix = (COSArray) cosDictionary.getItem(COSName.MATRIX);
        Assertions.assertNotNull(actualMatrix, "Matrix COSArray should not be null");
        float[] actualValues = actualMatrix.toFloatArray();
        double[] expectedDoubleValues = new double[6];
        transform.getMatrix(expectedDoubleValues);
        Assertions.assertEquals(6, actualValues.length, "Matrix array should contain 6 elements");
        for (int i = 0; i < 6; i++) {
            Assertions.assertEquals((float) expectedDoubleValues[i], actualValues[i], 0.0001f, "Matrix value at index " + i + " should match the expected value");
        }
    }
}