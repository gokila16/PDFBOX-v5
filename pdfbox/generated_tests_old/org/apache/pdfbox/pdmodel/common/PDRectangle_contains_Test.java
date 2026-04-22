package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDRectangle_contains_Test {

    private PDRectangle rectangle;

    @BeforeEach
    void setUp() {
        // Create a rectangle with lower left corner (1, 1) and upper right corner (5, 5)
        rectangle = new PDRectangle(1, 1, 4, 4); // width = 4, height = 4
    }

    @Test
    void testContainsPointInsideRectangle() {
        // Test a point that is clearly inside the rectangle
        float xInside = 3.0f;
        float yInside = 3.0f;
        assertTrue(rectangle.contains(xInside, yInside), 
                   "The point (3, 3) should be inside the rectangle.");
    }

    @Test
    void testContainsPointOnLeftEdge() {
        // Test a point that is on the left edge of the rectangle
        float xOnLeftEdge = 1.0f;
        float yOnLeftEdge = 2.0f;
        assertTrue(rectangle.contains(xOnLeftEdge, yOnLeftEdge), 
                   "The point (1, 2) should be on the left edge of the rectangle.");
    }

    @Test
    void testContainsPointOnRightEdge() {
        // Test a point that is on the right edge of the rectangle
        float xOnRightEdge = 5.0f;
        float yOnRightEdge = 2.0f;
        assertTrue(rectangle.contains(xOnRightEdge, yOnRightEdge), 
                   "The point (5, 2) should be on the right edge of the rectangle.");
    }

    @Test
    void testContainsPointOnBottomEdge() {
        // Test a point that is on the bottom edge of the rectangle
        float xOnBottomEdge = 3.0f;
        float yOnBottomEdge = 1.0f;
        assertTrue(rectangle.contains(xOnBottomEdge, yOnBottomEdge), 
                   "The point (3, 1) should be on the bottom edge of the rectangle.");
    }

    @Test
    void testContainsPointOnTopEdge() {
        // Test a point that is on the top edge of the rectangle
        float xOnTopEdge = 3.0f;
        float yOnTopEdge = 5.0f;
        assertTrue(rectangle.contains(xOnTopEdge, yOnTopEdge), 
                   "The point (3, 5) should be on the top edge of the rectangle.");
    }

    @Test
    void testDoesNotContainPointOutsideRectangle() {
        // Test a point that is clearly outside the rectangle
        float xOutside = 0.0f;
        float yOutside = 0.0f;
        assertFalse(rectangle.contains(xOutside, yOutside), 
                    "The point (0, 0) should be outside the rectangle.");
    }

    @Test
    void testDoesNotContainPointOnLeftOutside() {
        // Test a point that is just outside the left edge of the rectangle
        float xOutsideLeft = 0.5f;
        float yOnEdge = 3.0f;
        assertFalse(rectangle.contains(xOutsideLeft, yOnEdge), 
                    "The point (0.5, 3) should be outside the rectangle.");
    }

    @Test
    void testDoesNotContainPointOnRightOutside() {
        // Test a point that is just outside the right edge of the rectangle
        float xOutsideRight = 5.5f;
        float yOnEdge = 3.0f;
        assertFalse(rectangle.contains(xOutsideRight, yOnEdge), 
                    "The point (5.5, 3) should be outside the rectangle.");
    }

    @Test
    void testDoesNotContainPointOnBottomOutside() {
        // Test a point that is just outside the bottom edge of the rectangle
        float xOnEdge = 3.0f;
        float yOutsideBottom = 0.5f;
        assertFalse(rectangle.contains(xOnEdge, yOutsideBottom), 
                    "The point (3, 0.5) should be outside the rectangle.");
    }

    @Test
    void testDoesNotContainPointOnTopOutside() {
        // Test a point that is just outside the top edge of the rectangle
        float xOnEdge = 3.0f;
        float yOutsideTop = 5.5f;
        assertFalse(rectangle.contains(xOnEdge, yOutsideTop), 
                    "The point (3, 5.5) should be outside the rectangle.");
    }
}