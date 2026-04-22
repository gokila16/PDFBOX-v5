package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.text.TextPosition;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;

public class TextPosition_contains_Test {

    @Test
    void testNoXOverlapTp2Left() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely to the left of the receiver, with no X overlap.
        // Covers branches: Branch 1.1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 10.0f, (Matrix)null, 5.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testNoXOverlapTp2Right() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` is entirely to the right of the receiver, with no X overlap.
        // Covers branches: Branch 1.2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 25.0f, 10.0f, (Matrix)null, 5.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testNoYOverlapTp2Below() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` has X overlap but is entirely below the receiver.
        // Covers branches: Branch 1.3, Branch 2.1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 0.0f, (Matrix)null, 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testNoYOverlapTp2Above() throws Exception {
        // Scenario: Verifies that `contains` returns false when `tp2` has X overlap but is entirely above the receiver.
        // Covers branches: Branch 1.3, Branch 2.2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 25.0f, (Matrix)null, 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testPartialXOverlapTp2StartsAfterEndsAfterHighOverlap() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` starts after and ends after receiver, with high X overlap percentage.
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 11.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testPartialXOverlapTp2StartsAfterEndsAfterLowOverlap() throws Exception {
        // Scenario: Verifies `contains` returns false when `tp2` starts after and ends after receiver, with low X overlap percentage.
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 19.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testPartialXOverlapTp2StartsBeforeEndsBeforeHighOverlap() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` starts before and ends before receiver, with high X overlap percentage.
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.3, Branch 4.1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 10.0f, (Matrix)null, 15.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testPartialXOverlapTp2StartsBeforeEndsBeforeLowOverlap() throws Exception {
        // Scenario: Verifies `contains` returns false when `tp2` starts before and ends before receiver, with low X overlap percentage.
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.3, Branch 4.2
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 10.0f, (Matrix)null, 10.5f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testFullContainment() throws Exception {
        // Scenario: Verifies `contains` returns true when `tp2` is fully contained within the receiver (X and Y overlap).
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.3, Branch 4.3, Branch 5.1
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 12.0f, 12.0f, (Matrix)null, 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testThisFullyContainedInTp2() throws Exception {
        // Scenario: Verifies `contains` returns true when the receiver is fully contained within `tp2` (X and Y overlap).
        // Covers branches: Branch 1.3, Branch 2.3, Branch 3.3
        // Setup:
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, (Matrix)null, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 0.0f, (Matrix)null, 30.0f, 30.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        boolean result = instance.contains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }
}