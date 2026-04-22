package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Assertions.assertFalse;

public class PDRectangle_contains_Test {

    @Test
    void containsPointInsideDegenerateRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        assertTrue(instance.contains(0.0f, 0.0f));
    }

    @Test
    void containsPointOutsideLeftOfDegenerateRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        assertFalse(instance.contains(-0.1f, 0.0f));
    }

    @Test
    void containsPointOutsideRightOfDegenerateRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        assertFalse(instance.contains(0.1f, 0.0f));
    }

    @Test
    void containsPointOutsideBelowDegenerateRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        assertFalse(instance.contains(0.0f, -0.1f));
    }

    @Test
    void containsPointOutsideAboveDegenerateRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        assertFalse(instance.contains(0.0f, 0.1f));
    }
}