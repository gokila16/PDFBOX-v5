package org.apache.pdfbox.pdmodel.common;

import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.PathIterator;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectangle_transform_Test {

    @Test
    void transformWithNullMatrixThrowsNPE() throws Exception {
        PDRectangle instance = new PDRectangle();
        Matrix matrix = (Matrix) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.transform(matrix));
    }

    @Test
    void transformWithIdentityMatrix() throws Exception {
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix(); // Default constructor creates an identity matrix
        Point2D.Float expectedTransformedPoint = matrix.transformPoint(0.0f, 0.0f); // Should be (0,0)

        GeneralPath resultPath = instance.transform(matrix);

        Assertions.assertNotNull(resultPath);
        PathIterator pathIterator = resultPath.getPathIterator(null);
        float[] coords = new float[6];

        Assertions.assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();

        Assertions.assertTrue(pathIterator.isDone());
    }

    @Test
    void transformWithTranslationMatrix() throws Exception {
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        float tx = 10.0f;
        float ty = 20.0f;
        matrix.translate(tx, ty);
        Point2D.Float expectedTransformedPoint = matrix.transformPoint(0.0f, 0.0f); // Should be (tx, ty)

        GeneralPath resultPath = instance.transform(matrix);

        Assertions.assertNotNull(resultPath);
        PathIterator pathIterator = resultPath.getPathIterator(null);
        float[] coords = new float[6];

        Assertions.assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();

        Assertions.assertTrue(pathIterator.isDone());
    }

    @Test
    void transformWithScalingMatrix() throws Exception {
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        float sx = 2.0f;
        float sy = 3.0f;
        matrix.scale(sx, sy);
        Point2D.Float expectedTransformedPoint = matrix.transformPoint(0.0f, 0.0f); // Should be (0,0)

        GeneralPath resultPath = instance.transform(matrix);

        Assertions.assertNotNull(resultPath);
        PathIterator pathIterator = resultPath.getPathIterator(null);
        float[] coords = new float[6];

        Assertions.assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();

        Assertions.assertTrue(pathIterator.isDone());
    }

    @Test
    void transformWithCombinedMatrix() throws Exception {
        PDRectangle instance = new PDRectangle();
        Matrix matrix = new Matrix();
        float tx = 5.0f;
        float ty = 15.0f;
        float sx = 2.0f;
        float sy = 0.5f;
        matrix.translate(tx, ty);
        matrix.scale(sx, sy);
        Point2D.Float expectedTransformedPoint = matrix.transformPoint(0.0f, 0.0f);

        GeneralPath resultPath = instance.transform(matrix);

        Assertions.assertNotNull(resultPath);
        PathIterator pathIterator = resultPath.getPathIterator(null);
        float[] coords = new float[6];

        Assertions.assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        Assertions.assertEquals(expectedTransformedPoint.getX(), coords[0], 0.001f);
        Assertions.assertEquals(expectedTransformedPoint.getY(), coords[1], 0.001f);
        pathIterator.next();

        Assertions.assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();

        Assertions.assertTrue(pathIterator.isDone());
    }
}