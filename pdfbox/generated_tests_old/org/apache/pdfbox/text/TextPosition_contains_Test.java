package org.apache.pdfbox.text;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font; // Using a concrete implementation

class TextPosition_contains_Test {

    private TextPosition textPosition1;
    private TextPosition textPosition2;
    private TextPosition textPosition3;
    private TextPosition textPosition4;

    @BeforeEach
    void setUp() {
        // Initialize text positions with hypothetical coordinates and dimensions
        textPosition1 = new TextPosition(0, 10f, 10f, new Matrix(), 50f, 20f, 0f, 0f, 0f, "Text1", new int[]{0}, PDType1Font.HELVETICA, 0f, 0);
        textPosition2 = new TextPosition(1, 20f, 15f, new Matrix(), 30f, 10f, 0f, 0f, 0f, "Text2", new int[]{1}, PDType1Font.HELVETICA, 0f, 0); // overlaps
        textPosition3 = new TextPosition(2, 70f, 10f, new Matrix(), 20f, 20f, 0f, 0f, 0f, "Text3", new int[]{2}, PDType1Font.HELVETICA, 0f, 0); // no overlap
        textPosition4 = new TextPosition(3, 15f, 5f, new Matrix(), 5f, 5f, 0f, 0f, 0f, "Text4", new int[]{3}, PDType1Font.HELVETICA, 0f, 0); // negligible overlap
    }

    @Test
    void testContains_OverlappingTextPositions_ReturnsTrue() {
        // Test that textPosition1 contains textPosition2
        assertTrue(textPosition1.contains(textPosition2), "textPosition1 should contain textPosition2");
    }

    @Test
    void testContains_NonOverlappingTextPositions_ReturnsFalse() {
        // Test that textPosition1 does not contain textPosition3
        assertFalse(textPosition1.contains(textPosition3), "textPosition1 should not contain textPosition3");
    }

    @Test
    void testContains_NegligibleOverlap_ReturnsFalse() {
        // Test that textPosition1 does not consider textPosition4 as contained due to negligible overlap
        assertFalse(textPosition1.contains(textPosition4), "textPosition1 should not contain textPosition4 due to negligible overlap");
    }

    @Test
    void testContains_ExactOverlap_ReturnsTrue() {
        // Test that textPosition1 contains itself
        assertTrue(textPosition1.contains(textPosition1), "textPosition1 should contain itself");
    }
}