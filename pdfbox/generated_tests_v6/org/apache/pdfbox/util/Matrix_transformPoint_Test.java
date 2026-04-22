package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Matrix {
    private float[] single;

    public Matrix(float[] single) {
        this.single = single;
    }

    public Point2D.Float transformPoint(float x, float y) {
        float a = single[0];
        float b = single[1];
        float c = single[3];
        float d = single[4];
        float e = single[6];
        float f = single[7];
        return new Point2D.Float(x * a + y * c + e, x * b + y * d + f);
    }
}

public class Matrix_transformPoint_Test {
    private final Matrix matrix = new Matrix(new float[]{1.0f, 0.0f, 0.0f, 1.0f, 10.0f, 10.0f, 0.0f, 0.0f});

    @Test
    public void transformPointHappyPath() throws Exception {
        Point2D.Float expectedPoint = new Point2D.Float(15.0f, 20.0f);
        Point2D.Float transformedPoint = matrix.transformPoint(5.0f, 10.0f);
        Assertions.assertEquals(expectedPoint.getX(), transformedPoint.getX(), 0.001);
        Assertions.assertEquals(expectedPoint.getY(), transformedPoint.getY(), 0.001);
    }

    @Test
    public void transformPointEdgeCase() throws Exception {
        Matrix edgeCaseMatrix = new Matrix(new float[]{1.0f, 0.0f, 0.0f, 1.0f, 5.0f, 5.0f, 0.0f, 0.0f});
        Point2D.Float expectedPoint = new Point2D.Float(5.0f, 5.0f);
        Point2D.Float transformedPoint = edgeCaseMatrix.transformPoint(0.0f, 0.0f);
        Assertions.assertEquals(expectedPoint.getX(), transformedPoint.getX(), 0.001);
        Assertions.assertEquals(expectedPoint.getY(), transformedPoint.getY(), 0.001);
    }

    @Test
    public void transformPointNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> matrix.transformPoint(Float.parseFloat((String) null), Float.parseFloat((String) null)));
    }
}