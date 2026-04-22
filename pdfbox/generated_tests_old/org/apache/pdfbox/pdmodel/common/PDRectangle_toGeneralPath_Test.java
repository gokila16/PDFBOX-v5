package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.GeneralPath;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDRectangle_toGeneralPath_Test {

    private PDRectangle rectangle;

    @BeforeEach
    void setUp() {
        // Initialize the rectangle with specific coordinates
        rectangle = new PDRectangle(10, 20, 30, 40); // x1=10, y1=20, width=30, height=40
    }

    @Test
    void testToGeneralPath() {
        // Generate the GeneralPath from the rectangle
        GeneralPath path = rectangle.toGeneralPath();

        // Verify the path contains the expected points
        float[] coords = new float[6];
        java.awt.geom.PathIterator iterator = path.getPathIterator(null);

        // Check the starting point
        iterator.currentSegment(coords);
        assertEquals(10, coords[0], "The starting x coordinate should be 10");
        assertEquals(20, coords[1], "The starting y coordinate should be 20");

        // Move to the next point
        iterator.next();
        iterator.currentSegment(coords);
        assertEquals(40, coords[0], "The second x coordinate should be 40");
        assertEquals(20, coords[1], "The second y coordinate should be 20");

        // Move to the next point
        iterator.next();
        iterator.currentSegment(coords);
        assertEquals(40, coords[0], "The third x coordinate should be 40");
        assertEquals(60, coords[1], "The third y coordinate should be 60");

        // Move to the next point
        iterator.next();
        iterator.currentSegment(coords);
        assertEquals(10, coords[0], "The fourth x coordinate should be 10");
        assertEquals(60, coords[1], "The fourth y coordinate should be 60");

        // Check if the path is closed
        assertEquals(GeneralPath.WIND_NON_ZERO, path.getWindingRule(), "The path should be closed");
    }
}