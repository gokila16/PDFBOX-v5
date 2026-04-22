import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

class Matrix {
    private float[] single;

    public Matrix(float[] single) {
        this.single = single;
    }

    public void scale(float sx, float sy) {
        single[0] *= sx;
        single[1] *= sx;
        single[2] *= sx;
        single[3] *= sy;
        single[4] *= sy;
        single[5] *= sy;
        checkFloatValues(single);
    }

    public float[] getSingle() {
        return single;
    }

    private void checkFloatValues(float[] values) {
        // Implementation not shown
    }
}

public class Matrix_scale_Test {

    @Test
    public void testScaleHappyPath() throws Exception {
        float[] single = new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f}; // Initial matrix values
        Matrix matrix = new Matrix(single);
        matrix.scale(2.0f, 3.0f);
        Assertions.assertArrayEquals(new float[]{2.0f, 2.0f, 2.0f, 3.0f, 3.0f, 3.0f}, matrix.getSingle());
    }

    @Test
    public void testScaleEdgeCase() throws Exception {
        float[] single = new float[]{1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f}; // Initial matrix values
        Matrix matrix = new Matrix(single);
        matrix.scale(0.0f, 0.0f);
        Assertions.assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, matrix.getSingle());
    }

    @Test
    public void testScaleNullInput() throws Exception {
        Matrix matrix = new Matrix(new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f}); // Create a matrix instance
        Assertions.assertThrows(NullPointerException.class, () -> matrix.scale((Float) null, (Float) null)); // Assuming scale method can handle null
    }
}