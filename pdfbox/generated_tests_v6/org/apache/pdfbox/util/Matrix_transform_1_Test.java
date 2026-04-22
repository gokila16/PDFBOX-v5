package org.apache.pdfbox.util;

import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Vector {
    private final float x;
    private final float y;

    public Vector(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
}

public class Matrix_transform_1_Test {

    private float[] single = new float[]{1.0f, 2.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 0.0f};

    public Vector transform(Vector vector) {
        if (vector == null) {
            throw new NullPointerException();
        }
        float a = single[0];
        float b = single[1];
        float c = single[3];
        float d = single[4];
        float e = single[6];
        float f = single[7];
        float x = vector.getX();
        float y = vector.getY();
        return new Vector(x * a + y * c + e, x * b + y * d + f);
    }

    @Test
    public void transformHappyPath() throws Exception {
        Vector vector = new Vector(1.0f, 2.0f);
        Vector result = transform(vector);
        float expectedX = 5.0f; // 1.0 * 1.0 + 2.0 * 0.0 + 3.0
        float expectedY = 4.0f; // 1.0 * 2.0 + 2.0 * 1.0 + 0.0
        Assertions.assertEquals(expectedX, result.getX());
        Assertions.assertEquals(expectedY, result.getY());
    }

    @Test
    public void transformEdgeCase() throws Exception {
        Vector vector = new Vector(0.0f, 0.0f);
        Vector result = transform(vector);
        Assertions.assertEquals(3.0, result.getX());
        Assertions.assertEquals(0.0, result.getY());
    }

    @Test
    public void transformNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> transform(null));
    }
}