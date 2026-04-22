package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectangle_contains_Test {

    @Test
    public void containsReturnsTrueForPointInsideRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        boolean result = instance.contains(0.0f, 0.0f);
        Assertions.assertTrue(result);
    }

    @Test
    public void containsReturnsFalseForPointOutsideRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        boolean result = instance.contains(-1.0f, -1.0f);
        Assertions.assertFalse(result);
    }

    @Test
    public void containsThrowsExceptionForInvalidCoordinates() throws Exception {
        PDRectangle instance = new PDRectangle();
        Assertions.assertThrows(NullPointerException.class, () -> instance.contains((Float) null, (Float) null));
    }
}