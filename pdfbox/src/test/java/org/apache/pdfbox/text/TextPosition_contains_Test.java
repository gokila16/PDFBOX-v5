package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.text.TextPosition;
import org.apache.pdfbox.util.Matrix;

public class TextPosition_contains_Test {

    @Test
    public void testContains_noXOverlap_tp2ToLeft() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely to the left of `this` (no X overlap).
        // Covers branches: Branch 1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_noXOverlap_tp2ToRight() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely to the right of `this` (no X overlap).
        // Covers branches: Branch 1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 20.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_noYOverlap_tp2Above() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely above `this` (no Y overlap).
        // Covers branches: Branch 2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 0.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_noYOverlap_tp2Below() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely below `this` (no Y overlap).
        // Covers branches: Branch 2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 20.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_tp2StartsInsideEndsRight_sufficientOverlap() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` starts inside `this` and ends to the right, with X overlap > 15%.
        // Covers branches: Branch 3, Branch 3a
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-20, width=10
        TextPosition tp2 = new TextPosition(0, 12.0f, 10.0f, new Matrix(), 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 12-22, overlap=8, percent=0.8
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    public void testContains_tp2StartsInsideEndsRight_insufficientOverlap() throws Exception {
        // Scenario: Verifies `contains` returns false when `tp2` starts inside `this` and ends to the right, with X overlap <= 15%.
        // Covers branches: Branch 3, Branch 3b
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 100.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-110, width=100
        // Adjusted tp2 width to 100.0f to make overlapPercent = 0.01 (1/100) which is <= 0.15
        TextPosition tp2 = new TextPosition(0, 109.0f, 10.0f, new Matrix(), 100.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 109-209, overlap=1, percent=0.01
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_tp2StartsLeftEndsInside_sufficientOverlap() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` starts to the left and ends inside `this`, with X overlap > 15%.
        // Covers branches: Branch 4, Branch 4a
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-20, width=10
        TextPosition tp2 = new TextPosition(0, 8.0f, 10.0f, new Matrix(), 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 8-18, overlap=8, percent=0.8
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    public void testContains_tp2StartsLeftEndsInside_insufficientOverlap() throws Exception {
        // Scenario: Verifies `contains` returns false when `tp2` starts to the left and ends inside `this`, with X overlap <= 15%.
        // Covers branches: Branch 4, Branch 4b
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 100.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-110, width=100
        // Adjusted tp2 x to 4.0f and width to 7.0f to make overlapX = 1 and overlapPercent = 1/7 = 0.1428... which is <= 0.15
        TextPosition tp2 = new TextPosition(0, 4.0f, 10.0f, new Matrix(), 7.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 4-11, overlap=1, percent=0.1428...
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void testContains_tp2FullyContained() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` is fully contained within `this` (both X and Y).
        // Covers branches: Branch 5
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-20, thisY: 10-20
        TextPosition tp2 = new TextPosition(0, 12.0f, 12.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 12-17, tp2Y: 12-17
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    public void testContains_exactMatch() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` is an exact match for `this`.
        // Covers branches: Branch 5
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // thisX: 10-20, thisY: 10-20
        TextPosition tp2 = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, null, 0.0f, 0); // tp2X: 10-20, tp2Y: 10-20
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }
}