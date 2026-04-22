package org.apache.pdfbox.contentstream;

import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.IOException;

public class PDFStreamEngine_transformedPoint_Test {

    @Test
    public void transformedPoint_emptyGraphicsStack_throwsNullPointerException() throws IOException { // FIX: Added throws IOException to handle the constructor's declared exception
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        float x = 0.0f;
        float y = 0.0f;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.transformedPoint(x, y));
    }

    @Test
    public void transformedPoint_identityMatrix_returnsSamePoint() throws Exception {
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        PDRectangle pdRectangle = new PDRectangle();
        PDGraphicsState graphicsState = new PDGraphicsState(pdRectangle);
        Matrix identityMatrix = new Matrix(); // Default constructor creates an identity matrix
        graphicsState.setCurrentTransformationMatrix(identityMatrix);
        instance.setGraphicsState(graphicsState);
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(10.0f, result.x, 0.001f);
        Assertions.assertEquals(20.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPoint_translationMatrix_returnsTranslatedPoint() throws Exception {
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        PDRectangle pdRectangle = new PDRectangle();
        PDGraphicsState graphicsState = new PDGraphicsState(pdRectangle);
        // Translate by (5, -3)
        Matrix translationMatrix = Matrix.getTranslateInstance(5.0f, -3.0f);
        graphicsState.setCurrentTransformationMatrix(translationMatrix);
        instance.setGraphicsState(graphicsState);
        float x = 10.0f;
        float y = 20.0f; // Expected: (10+5, 20-3) = (15, 17)

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(15.0f, result.x, 0.001f);
        Assertions.assertEquals(17.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPoint_scalingMatrix_returnsScaledPoint() throws Exception {
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        PDRectangle pdRectangle = new PDRectangle();
        PDGraphicsState graphicsState = new PDGraphicsState(pdRectangle);
        // Scale by (2, 0.5)
        Matrix scalingMatrix = Matrix.getScaleInstance(2.0f, 0.5f);
        graphicsState.setCurrentTransformationMatrix(scalingMatrix);
        instance.setGraphicsState(graphicsState);
        float x = 10.0f;
        float y = 20.0f; // Expected: (10*2, 20*0.5) = (20, 10)

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(20.0f, result.x, 0.001f);
        Assertions.assertEquals(10.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPoint_rotationMatrix_returnsRotatedPoint() throws Exception {
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        PDRectangle pdRectangle = new PDRectangle();
        PDGraphicsState graphicsState = new PDGraphicsState(pdRectangle);
        // Rotate 90 degrees clockwise (-PI/2 radians)
        Matrix rotationMatrix = Matrix.getRotateInstance(-Math.PI / 2);
        graphicsState.setCurrentTransformationMatrix(rotationMatrix);
        instance.setGraphicsState(graphicsState);
        float x = 1.0f;
        float y = 0.0f; // Expected: (1,0) rotated -90 degrees is (0, -1)

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(0.0f, result.x, 0.001f);
        Assertions.assertEquals(-1.0f, result.y, 0.001f);
    }

    @Test
    public void transformedPoint_combinedMatrix_returnsTransformedPoint() throws Exception {
        // Setup:
        PDFStreamEngine instance = new PDFTextStripper();
        PDRectangle pdRectangle = new PDRectangle();
        PDGraphicsState graphicsState = new PDGraphicsState(pdRectangle);
        // Scale by (2, 2) then translate by (5, 5) to match expected output (25, 45) for (10, 20)
        // (10*2, 20*2) = (20, 40)
        // (20+5, 40+5) = (25, 45)
        Matrix combinedMatrix = Matrix.getScaleInstance(2.0f, 2.0f);
        combinedMatrix.translate(5.0f, 5.0f); // Applies translation after current matrix
        graphicsState.setCurrentTransformationMatrix(combinedMatrix);
        instance.setGraphicsState(graphicsState);
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(25.0f, result.x, 0.001f);
        Assertions.assertEquals(45.0f, result.y, 0.001f);
    }
}