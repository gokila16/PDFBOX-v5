package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;
import java.awt.geom.Path2D;
import java.awt.RenderingHints;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PageDrawer_appendRectangle_Test {

    private PageDrawer pageDrawer;
    private Path2D linePath;

    @BeforeEach
    void setUp() {
        // Create a mock or real instance of PDFRenderer and PDPage as needed
        PDFRenderer pdfRenderer = null; // Replace with actual instance if available
        PDPage pdPage = null; // Replace with actual instance if available
        boolean isPrinting = false; // Set as needed
        RenderDestination renderDestination = null; // Replace with actual instance if available
        RenderingHints renderingHints = new RenderingHints(null); // Replace with actual hints if needed
        float scale = 1.0f; // Set scale as needed

        // Create PageDrawerParameters with required parameters
        PageDrawerParameters parameters = new PageDrawerParameters(pdfRenderer, pdPage, isPrinting, renderDestination, renderingHints, scale);
        pageDrawer = new PageDrawer(parameters);
        linePath = new Path2D.Float();
    }

    @Test
    void testAppendRectangle_CreatesCorrectPath() {
        // Arrange: Define the points for the rectangle
        Point2D pointA = new Point2D.Double(0, 0);
        Point2D pointB = new Point2D.Double(0, 10);
        Point2D pointC = new Point2D.Double(10, 10);
        Point2D pointD = new Point2D.Double(10, 0);

        // Act: Append the rectangle to the linePath
        pageDrawer.appendRectangle(pointA, pointB, pointC, pointD);

        // Assert: Verify the path contains the expected points
        double[] expectedCoordinates = new double[]{
                0, 0,  // pointA
                0, 10, // pointB
                10, 10,// pointC
                10, 0, // pointD
                0, 0   // back to pointA to close the path
        };

        double[] actualCoordinates = new double[expectedCoordinates.length];
        int index = 0;

        // Use the correct PathIterator from Path2D
        Path2D.Float path = (Path2D.Float) linePath;
        for (Path2D.Float.PathIterator it = path.getPathIterator(null); !it.isDone(); it.next()) {
            double[] coords = new double[6];
            int type = it.currentSegment(coords);
            if (type != Path2D.WIND_NON_ZERO) {
                actualCoordinates[index++] = coords[0];
                actualCoordinates[index++] = coords[1];
            }
        }

        // Check if the actual coordinates match the expected coordinates
        for (int i = 0; i < expectedCoordinates.length; i++) {
            assertEquals(expectedCoordinates[i], actualCoordinates[i], 0.001, "Coordinates do not match at index: " + i);
        }
    }
}