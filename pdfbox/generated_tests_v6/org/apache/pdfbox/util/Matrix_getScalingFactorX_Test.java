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

public class Matrix_getScalingFactorX_Test {

    private float[] single;

    public float getScalingFactorX() {
        if (Float.compare(single[1], 0.0f) != 0) {
            return (float) Math.sqrt(Math.pow(single[0], 2) +
                                      Math.pow(single[1], 2));
        }
        return single[0];
    }

    @Test
    public void happyPathTest() throws Exception {
        single = new float[]{3.0f, 4.0f};
        float scalingFactorX = getScalingFactorX();
        assertEquals(5.0f, scalingFactorX, "The x-scaling factor should be 5.0 when scale is 3.0 and shear is 4.0.");
    }

    @Test
    public void edgeCaseTestWhenShearIsZero() throws Exception {
        single = new float[]{5.0f, 0.0f};
        float scalingFactorX = getScalingFactorX();
        assertEquals(5.0f, scalingFactorX, "The x-scaling factor should be 5.0 when shear is zero.");
    }

    @Test
    public void exceptionTestWhenInputIsNull() throws Exception {
        single = null;
        assertThrows(NullPointerException.class, () -> getScalingFactorX());
    }
}