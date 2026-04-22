package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDRectangle_createRetranslatedRectangle_Test {

    @Test
    public void createRetranslatedRectangle_standardPositiveCoordinates() throws Exception {
        // Scenario: Verifies that a rectangle with positive lower-left and upper-right coordinates is correctly retranslated to the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100.0f);
        instance.setLowerLeftY(100.0f);
        instance.setUpperRightX(400.0f);
        instance.setUpperRightY(400.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(300.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(300.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }

    @Test
    public void createRetranslatedRectangle_rectangleAtOrigin() throws Exception {
        // Scenario: Verifies that a rectangle already at the origin is retranslated correctly (i.e., remains unchanged in its relative position).
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0.0f);
        instance.setLowerLeftY(0.0f);
        instance.setUpperRightX(200.0f);
        instance.setUpperRightY(150.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(200.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(150.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }

    @Test
    public void createRetranslatedRectangle_negativeCoordinates() throws Exception {
        // Scenario: Verifies that a rectangle with negative lower-left coordinates is correctly retranslated to the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(-50.0f);
        instance.setLowerLeftY(-100.0f);
        instance.setUpperRightX(150.0f);
        instance.setUpperRightY(200.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(200.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(300.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }

    @Test
    public void createRetranslatedRectangle_degeneratePoint() throws Exception {
        // Scenario: Verifies that a degenerate rectangle (a point) is correctly retranslated to the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(50.0f);
        instance.setLowerLeftY(50.0f);
        instance.setUpperRightX(50.0f);
        instance.setUpperRightY(50.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }

    @Test
    public void createRetranslatedRectangle_degenerateHorizontalLine() throws Exception {
        // Scenario: Verifies that a degenerate rectangle (a horizontal line) is correctly retranslated to the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(100.0f);
        instance.setUpperRightY(20.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(90.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }

    @Test
    public void createRetranslatedRectangle_degenerateVerticalLine() throws Exception {
        // Scenario: Verifies that a degenerate rectangle (a vertical line) is correctly retranslated to the origin.
        // Covers branches: Branch 1
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(100.0f);
        // Method calls:
        PDRectangle retranslatedRectangle = instance.createRetranslatedRectangle();
        // Assertions:
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(0.0f, retranslatedRectangle.getUpperRightX(), 0.001f);
        Assertions.assertEquals(80.0f, retranslatedRectangle.getUpperRightY(), 0.001f);
    }
}