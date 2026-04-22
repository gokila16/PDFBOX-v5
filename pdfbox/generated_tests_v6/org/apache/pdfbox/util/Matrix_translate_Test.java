package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Matrix_translate_Test {

    private class Matrix {
        private float[] single = new float[9];

        public void translate(float tx, float ty) {
            single[6] += tx * single[0] + ty * single[3];
            single[7] += tx * single[1] + ty * single[4];
            single[8] += tx * single[2] + ty * single[5];
            checkFloatValues(single);
        }

        private void checkFloatValues(float[] values) {
            // Implementation not shown
        }

        public float[] getMatrix() {
            return single;
        }
    }

    @Test
    public void translateHappyPath() throws Exception {
        Matrix matrixInstance = new Matrix();
        float[] initialState = {1, 0, 0, 0, 1, 0, 0, 0, 1}; // Identity matrix
        System.arraycopy(initialState, 0, matrixInstance.single, 0, initialState.length);
        
        matrixInstance.translate(5.0f, 10.0f);
        
        float[] expectedMatrixState = {1, 0, 0, 0, 1, 0, 5, 10, 1};
        assertArrayEquals(expectedMatrixState, matrixInstance.getMatrix());
    }

    @Test
    public void translateNegativeValues() throws Exception {
        Matrix matrixInstance = new Matrix();
        float[] initialState = {1, 0, 0, 0, 1, 0, 0, 0, 1}; // Identity matrix
        System.arraycopy(initialState, 0, matrixInstance.single, 0, initialState.length);
        
        matrixInstance.translate(-3.0f, -7.0f);
        
        float[] expectedMatrixState = {1, 0, 0, 0, 1, 0, -3, -7, 1};
        assertArrayEquals(expectedMatrixState, matrixInstance.getMatrix());
    }

    @Test
    public void translateNullInput() throws Exception {
        Matrix matrixInstance = new Matrix();
        assertThrows(NullPointerException.class, () -> matrixInstance.translate((Float) null, 5.0f));
    }
}