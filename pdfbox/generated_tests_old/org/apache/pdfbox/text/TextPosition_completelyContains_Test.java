package org.apache.pdfbox.text;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.util.Matrix;

class TextPosition_completelyContains_Test {

    private TextPosition outerTextPosition;
    private TextPosition innerTextPosition;

    @BeforeEach
    void setUp() {
        // Create an outer TextPosition with specific coordinates and dimensions
        outerTextPosition = new TextPosition(0, 10, 10, new Matrix(), 0, 0, 0, 0, 0, "outer", null, null, 0, 0);

        // Create an inner TextPosition that is completely within the outer one
        innerTextPosition = new TextPosition(0, 12, 5, new Matrix(), 0, 0, 0, 0, 0, "inner", null, null, 0, 0);
    }

    @Test
    void testCompletelyContains_InnerTextPosition_ShouldReturnTrue() {
        // Verify that the outer TextPosition completely contains the inner one
        boolean result = outerTextPosition.completelyContains(innerTextPosition);
        assertTrue(result, "The outer TextPosition should completely contain the inner TextPosition.");
    }

    @Test
    void testCompletelyContains_InnerTextPositionOutsideLeft_ShouldReturnFalse() {
        // Create an inner TextPosition that is outside the left boundary of the outer one
        TextPosition outsideLeftTextPosition = new TextPosition(-5, 12, 5, new Matrix(), 0, 0, 0, 0, 0, "outsideLeft", null, null, 0, 0);
        boolean result = outerTextPosition.completelyContains(outsideLeftTextPosition);
        assertFalse(result, "The outer TextPosition should not contain the TextPosition outside its left boundary.");
    }

    @Test
    void testCompletelyContains_InnerTextPositionOutsideRight_ShouldReturnFalse() {
        // Create an inner TextPosition that is outside the right boundary of the outer one
        TextPosition outsideRightTextPosition = new TextPosition(10, 12, 5, new Matrix(), 0, 0, 0, 0, 0, "outsideRight", null, null, 0, 0);
        boolean result = outerTextPosition.completelyContains(outsideRightTextPosition);
        assertFalse(result, "The outer TextPosition should not contain the TextPosition outside its right boundary.");
    }

    @Test
    void testCompletelyContains_InnerTextPositionOutsideTop_ShouldReturnFalse() {
        // Create an inner TextPosition that is outside the top boundary of the outer one
        TextPosition outsideTopTextPosition = new TextPosition(0, 5, 5, new Matrix(), 0, 0, 0, 0, 0, "outsideTop", null, null, 0, 0);
        boolean result = outerTextPosition.completelyContains(outsideTopTextPosition);
        assertFalse(result, "The outer TextPosition should not contain the TextPosition outside its top boundary.");
    }

    @Test
    void testCompletelyContains_InnerTextPositionOutsideBottom_ShouldReturnFalse() {
        // Create an inner TextPosition that is outside the bottom boundary of the outer one
        TextPosition outsideBottomTextPosition = new TextPosition(0, 20, 5, new Matrix(), 0, 0, 0, 0, 0, "outsideBottom", null, null, 0, 0);
        boolean result = outerTextPosition.completelyContains(outsideBottomTextPosition);
        assertFalse(result, "The outer TextPosition should not contain the TextPosition outside its bottom boundary.");
    }
}