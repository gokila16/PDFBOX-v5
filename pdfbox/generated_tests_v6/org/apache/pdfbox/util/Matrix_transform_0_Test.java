package org.apache.pdfbox.util;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Matrix_transform_0_Test {

    private float[] single = {1.0f, 0.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 2.0f};

    public void transform(Point2D point) {
        float x = (float) point.getX();
        float y = (float) point.getY();
        float a = single[0];
        float b = single[1];
        float c = single[3];
        float d = single[4];
        float e = single[6];
        float f = single[7];
        point.setLocation(x * a + y * c + e, x * b + y * d + f);
    }

    @Test
    public void transformHappyPath() throws Exception {
        Point2D point = new Point2D.Double(1.0, 2.0);
        transform(point);
        double expectedX = 2.0; // 1.0 * 1.0 + 2.0 * 0.0 + 2.0
        double expectedY = 4.0; // 1.0 * 0.0 + 2.0 * 1.0 + 0.0
        Assertions.assertEquals(expectedX, point.getX());
        Assertions.assertEquals(expectedY, point.getY());
    }

    @Test
    public void transformEdgeCase() throws Exception {
        Point2D point = new Point2D.Double(0.0, 0.0);
        transform(point);
        double expectedX = 2.0; // 0.0 * 1.0 + 0.0 * 0.0 + 2.0
        double expectedY = 0.0; // 0.0 * 0.0 + 0.0 * 1.0 + 0.0
        Assertions.assertEquals(expectedX, point.getX());
        Assertions.assertEquals(expectedY, point.getY());
    }

    @Test
    public void transformNullPoint() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> transform(null));
    }
}