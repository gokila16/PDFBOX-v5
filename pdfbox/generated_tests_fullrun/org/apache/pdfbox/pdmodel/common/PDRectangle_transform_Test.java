package org.apache.pdfbox.pdmodel.common;

import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectangle_transform_Test {

    @Test
    public void transformWithIdentityMatrix() throws Exception {
        // Scenario: Verifies that transforming a zero-size rectangle with an identity matrix returns a path representing the original zero-size rectangle at the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        // Method calls:
        GeneralPath resultPath = instance.transform(matrix);
        // Assertions:
        Assertions.assertNotNull(resultPath, "Transformed path should not be null");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getX(), 0.001f, "Transformed path X bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getY(), 0.001f, "Transformed path Y bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getWidth(), 0.001f, "Transformed path width bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getHeight(), 0.001f, "Transformed path height bound should be 0");
    }

    @Test
    public void transformWithTranslationMatrix() throws Exception {
        // Scenario: Verifies that transforming a zero-size rectangle with a translation matrix correctly shifts the path's origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        matrix.translate(10.0f, 20.0f);
        // Method calls:
        GeneralPath resultPath = instance.transform(matrix);
        // Assertions:
        Assertions.assertNotNull(resultPath, "Transformed path should not be null");
        Assertions.assertEquals(10.0f, resultPath.getBounds2D().getX(), 0.001f, "Transformed path X bound should be 10");
        Assertions.assertEquals(20.0f, resultPath.getBounds2D().getY(), 0.001f, "Transformed path Y bound should be 20");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getWidth(), 0.001f, "Transformed path width bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getHeight(), 0.001f, "Transformed path height bound should be 0");
    }

    @Test
    public void transformWithScalingMatrix() throws Exception {
        // Scenario: Verifies that transforming a zero-size rectangle with a scaling matrix results in a path that remains at the origin with zero size.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        matrix.scale(2.0f, 3.0f);
        // Method calls:
        GeneralPath resultPath = instance.transform(matrix);
        // Assertions:
        Assertions.assertNotNull(resultPath, "Transformed path should not be null");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getX(), 0.001f, "Transformed path X bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getY(), 0.001f, "Transformed path Y bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getWidth(), 0.001f, "Transformed path width bound should be 0");
        Assertions.assertEquals(0.0f, resultPath.getBounds2D().getHeight(), 0.001f, "Transformed path height bound should be 0");
    }

    @Test
    public void transformWithNullMatrixThrowsNPE() throws Exception {
        // Scenario: Verifies that passing a null matrix to the transform method throws a NullPointerException.
        // Covers branches: Branch 2
        // Setup:
        PDRectangle instance = new PDRectangle();
        Matrix matrix = (Matrix) null;
        // Method calls:
        // No direct method call, wrapped in assertThrows
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.transform(matrix), "Transforming with a null matrix should throw NullPointerException");
    }
}