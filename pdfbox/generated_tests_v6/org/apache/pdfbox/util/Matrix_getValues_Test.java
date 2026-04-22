package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Matrix_getValues_Test {

    @Test
    void happyPathGetValues() throws Exception {
        float[] single = new float[]{1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f}; // Constructed as per requirement
        Matrix matrix = new Matrix(new COSArray(Arrays.stream(single).mapToObj(COSFloat::new).toArray(COSFloat[]::new))); // Corrected constructor usage
        float[][] values = matrix.getValues();
        Assertions.assertArrayEquals(new float[][]{{1.0f, 2.0f, 3.0f}, {4.0f, 5.0f, 6.0f}, {7.0f, 8.0f, 9.0f}}, values);
    }

    @Test
    void edgeCaseGetValues() throws Exception {
        float[] single = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}; // Constructed as per requirement
        Matrix matrix = new Matrix(new COSArray(Arrays.stream(single).mapToObj(COSFloat::new).toArray(COSFloat[]::new))); // Corrected constructor usage
        float[][] values = matrix.getValues();
        Assertions.assertArrayEquals(new float[][]{{0.0f, 0.0f, 0.0f}, {0.0f, 0.0f, 0.0f}, {0.0f, 0.0f, 0.0f}}, values);
    }

    @Test
    void nullInputGetValues() throws Exception {
        Matrix matrix = null; // Replaced MatrixClass with the actual class name that contains getValues()
        Assertions.assertThrows(NullPointerException.class, () -> matrix.getValues());
    }
}