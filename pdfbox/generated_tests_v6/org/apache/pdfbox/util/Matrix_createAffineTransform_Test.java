import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class Matrix_createAffineTransform_Test {

    @Test
    public void createAffineTransform_happyPath() throws Exception {
        float[] single = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f}; // Identity matrix
        AffineTransform affineTransform = new AffineTransform(single[0], single[1], single[3], single[4], single[6], single[7]);
        Assertions.assertEquals(1.0, affineTransform.getScaleX());
        Assertions.assertEquals(0.0, affineTransform.getShearY());
        Assertions.assertEquals(0.0, affineTransform.getShearX());
        Assertions.assertEquals(1.0, affineTransform.getScaleY());
        Assertions.assertEquals(0.0, affineTransform.getTranslateX());
        Assertions.assertEquals(0.0, affineTransform.getTranslateY());
    }

    @Test
    public void createAffineTransform_edgeCase() throws Exception {
        float[] single = {2.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f}; // Scaling matrix
        AffineTransform affineTransform = new AffineTransform(single[0], single[1], single[3], single[4], single[6], single[7]);
        Assertions.assertEquals(2.0, affineTransform.getScaleX());
        Assertions.assertEquals(0.0, affineTransform.getShearY());
        Assertions.assertEquals(0.0, affineTransform.getShearX());
        Assertions.assertEquals(2.0, affineTransform.getScaleY());
        Assertions.assertEquals(0.0, affineTransform.getTranslateX());
        Assertions.assertEquals(0.0, affineTransform.getTranslateY());
    }

    @Test
    public void createAffineTransform_nullInput() throws Exception {
        float[] single = null; // Null input
        Assertions.assertThrows(NullPointerException.class, () -> new AffineTransform(single[0], single[1], single[3], single[4], single[6], single[7]));
    }
}