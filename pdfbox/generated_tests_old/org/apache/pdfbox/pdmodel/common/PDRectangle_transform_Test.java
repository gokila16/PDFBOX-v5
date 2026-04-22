package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import org.apache.pdfbox.util.Matrix;

public class PDRectangle_transform_Test {

    @Test
    public void testTransform() {
        // Arrange
        PDRectangle rectangle = new PDRectangle(0, 0, 10, 5); // Create a rectangle at (0,0) with width 10 and height 5
        Matrix transformationMatrix = new Matrix(); // Create a new Matrix instance
        transformationMatrix.translate(5, 5); // Translate by (5,5)

        // Act
        GeneralPath transformedPath = rectangle.transform(transformationMatrix);

        // Assert
        // The expected points after transformation
        Point2D.Float expectedP0 = new Point2D.Float(5, 5); // Lower left corner (0,0) -> (5,5)
        Point2D.Float expectedP1 = new Point2D.Float(15, 5); // Lower right corner (10,0) -> (15,5)
        Point2D.Float expectedP2 = new Point2D.Float(15, 10); // Upper right corner (10,5) -> (15,10)
        Point2D.Float expectedP3 = new Point2D.Float(5, 10); // Upper left corner (0,5) -> (5,10)

        // Check the path coordinates
        float[] coords = new float[6]; // 4 points + closePath
        int index = 0;
        for (int i = 0; i < 4; i++) {
            int segmentType = transformedPath.getPathIterator(null).currentSegment(coords);
            transformedPath.getPathIterator(null).next();
            switch (segmentType) {
                case GeneralPath.WIND_NON_ZERO: // This is just a placeholder; we need to check the coordinates
                    if (i == 0) {
                        assertEquals(expectedP0.getX(), coords[0], 0.001);
                        assertEquals(expectedP0.getY(), coords[1], 0.001);
                    } else if (i == 1) {
                        assertEquals(expectedP1.getX(), coords[0], 0.001);
                        assertEquals(expectedP1.getY(), coords[1], 0.001);
                    } else if (i == 2) {
                        assertEquals(expectedP2.getX(), coords[0], 0.001);
                        assertEquals(expectedP2.getY(), coords[1], 0.001);
                    } else if (i == 3) {
                        assertEquals(expectedP3.getX(), coords[0], 0.001);
                        assertEquals(expectedP3.getY(), coords[1], 0.001);
                    }
                    break;
            }
        }
    }
}