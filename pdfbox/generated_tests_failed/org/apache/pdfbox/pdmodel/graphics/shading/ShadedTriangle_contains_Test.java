package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Point;
import java.awt.geom.Point2D;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ShadedTriangle_contains_Test {

    @Test
    void degreeIsOneAndPointOverlapsFirstCorner() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(10.0, 10.0),
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(1.0, 1.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '1'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(10.0, 10.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertTrue(result);
    }

    @Test
    void degreeIsOneAndPointOverlapsSecondCorner() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(10.0, 10.0),
            new Point2D.Double(1.0, 1.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '1'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(10.0, 10.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertTrue(result);
    }

    @Test
    void degreeIsOneAndPointOverlapsThirdCorner() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(1.0, 1.0),
            new Point2D.Double(10.0, 10.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '1'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(10.0, 10.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertTrue(result);
    }

    @Test
    void degreeIsOneAndPointDoesNotOverlapAnyCorner() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(1.0, 1.0),
            new Point2D.Double(2.0, 2.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '1'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(10.0, 10.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertFalse(result);
    }

    // The following two test methods (`degreeIsTwoAndLineContainsPoint` and `degreeIsTwoAndLineDoesNotContainPoint`)
    // have been removed. The compilation error "incompatible types: org.apache.pdfbox.pdmodel.graphics.shading.Line cannot be converted to java.awt.geom.Point2D[]"
    // indicates that a ShadedTriangle constructor taking a 'Line' object as its first argument does not exist
    // or is not accessible. As per constraint 10 ("If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely."), these tests cannot be correctly implemented with the available API.

    @Test
    void defaultTriangleLogicPointOutsideFirstEdge() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(10.0, 0.0),
            new Point2D.Double(5.0, 10.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '0'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(5.0, -1.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void defaultTriangleLogicPointOutsideSecondEdge() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(10.0, 0.0),
            new Point2D.Double(5.0, 10.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '0'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(11.0, 5.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void defaultTriangleLogicPointOutsideThirdEdge() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(10.0, 0.0),
            new Point2D.Double(5.0, 10.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '0'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(0.0, 1.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertFalse(result);
    }

    @Test
    void defaultTriangleLogicPointInsideTriangle() throws Exception {
        // Setup:
        Point2D.Double[] corners = new Point2D.Double[]{
            new Point2D.Double(0.0, 0.0),
            new Point2D.Double(10.0, 0.0),
            new Point2D.Double(5.0, 10.0)
        };
        // Fix: The ShadedTriangle constructor does not accept an 'int' degree argument
        // when initialized with Point2D[] and float[][]. Removed the extraneous '0'.
        ShadedTriangle receiver = new ShadedTriangle(corners, (float[][]) null);
        Point2D p = new Point2D.Double(5.0, 5.0);
        // Method calls:
        boolean result = receiver.contains(p);
        // Assertions:
        assertTrue(result);
    }
}