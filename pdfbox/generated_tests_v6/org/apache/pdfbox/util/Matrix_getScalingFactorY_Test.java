package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Matrix {
    private float[] single;

    public Matrix(float[] single) {
        this.single = single;
    }

    public float getScalingFactorY() {
        if (Float.compare(single[3], 0.0f) != 0) {
            return (float) Math.sqrt(Math.pow(single[3], 2) +
                                      Math.pow(single[4], 2));
        }
        return single[4];
    }
}

public class Matrix_getScalingFactorY_Test {

    @Test
    public void happyPathTest() throws Exception {
        float[] single = {0.0f, 0.0f, 0.0f, 3.0f, 4.0f};
        Matrix instance = new Matrix(single);
        float scalingFactorY = instance.getScalingFactorY();
        assertEquals(5.0f, scalingFactorY, 0.001f);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        float[] single = {0.0f, 0.0f, 0.0f, 0.0f, 2.0f};
        Matrix instance = new Matrix(single);
        float scalingFactorY = instance.getScalingFactorY();
        assertEquals(2.0f, scalingFactorY, 0.001f);
    }

    @Test
    public void nullInputTest() throws Exception {
        Matrix instance = new Matrix(new float[5]);
        assertThrows(NullPointerException.class, () -> instance.getScalingFactorY());
    }
}