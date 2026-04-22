package org.apache.pdfbox.pdmodel.common;

import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectangle_transform_Test {

    @Test
    public void transformHappyPath() throws Exception {
        PDRectangle instance = new PDRectangle(0, 0, 100, 100); // Assuming constructor exists
        Matrix matrix = new Matrix();
        GeneralPath path = instance.transform(matrix);
        
        Assertions.assertNotNull(path);
        float expectedX = 0; // Define expected values
        float expectedY = 0;
        float expectedWidth = 100;
        float expectedHeight = 100;
        Assertions.assertEquals(expectedX, path.getBounds2D().getX());
        Assertions.assertEquals(expectedY, path.getBounds2D().getY());
        Assertions.assertEquals(expectedWidth, path.getBounds2D().getWidth());
        Assertions.assertEquals(expectedHeight, path.getBounds2D().getHeight());
    }

    @Test
    public void transformWithScaling() throws Exception {
        PDRectangle instance = new PDRectangle(0, 0, 100, 100); // Assuming constructor exists
        Matrix matrix = new Matrix();
        matrix.scale(2.0f, 2.0f);
        GeneralPath path = instance.transform(matrix);
        
        Assertions.assertNotNull(path);
        float expectedScaledX = 0; // Define expected scaled values
        float expectedScaledY = 0;
        float expectedScaledWidth = 200;
        float expectedScaledHeight = 200;
        Assertions.assertEquals(expectedScaledX, path.getBounds2D().getX());
        Assertions.assertEquals(expectedScaledY, path.getBounds2D().getY());
        Assertions.assertEquals(expectedScaledWidth, path.getBounds2D().getWidth());
        Assertions.assertEquals(expectedScaledHeight, path.getBounds2D().getHeight());
    }

    @Test
    public void transformWithNullMatrix() throws Exception {
        PDRectangle instance = new PDRectangle(0, 0, 100, 100); // Assuming constructor exists
        Matrix matrix = null; // TODO: Ensure proper handling of null
        Assertions.assertThrows(NullPointerException.class, () -> instance.transform(matrix));
    }
}