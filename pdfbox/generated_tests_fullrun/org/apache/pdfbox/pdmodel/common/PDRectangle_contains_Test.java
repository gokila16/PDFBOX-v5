package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDRectangle_contains_Test {

    @Test
    @DisplayName("Verifies that a point strictly within the rectangle boundaries returns true.")
    void testContainsPointInsideRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = 5.0f;
        float y = 5.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    @DisplayName("Verifies that a point to the left of the rectangle returns false.")
    void testContainsPointLeftOfRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = -1.0f;
        float y = 5.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Verifies that a point to the right of the rectangle returns false.")
    void testContainsPointRightOfRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = 11.0f;
        float y = 5.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Verifies that a point below the rectangle returns false.")
    void testContainsPointBelowRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = 5.0f;
        float y = -1.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Verifies that a point above the rectangle returns false.")
    void testContainsPointAboveRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = 5.0f;
        float y = 11.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Verifies that a point exactly on the lower-left corner of the rectangle returns true.")
    void testContainsPointOnLowerLeftCorner() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle(0.0f, 0.0f, 10.0f, 10.0f); // Rectangle from (0,0) to (10,10)
        float x = 0.0f;
        float y = 0.0f;

        // Method calls:
        boolean result = instance.contains(x, y);

        // Assertions:
        Assertions.assertTrue(result);
    }
}