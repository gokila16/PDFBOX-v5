package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_contains_Test {

    @Test
    public void containsReturnsTrueWhenOverlapping() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 5.0f, 5.0f, matrix, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.contains(tp2);
        Assertions.assertTrue(result);
    }

    @Test
    public void containsReturnsFalseWhenNoOverlap() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 15.0f, 15.0f, matrix, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.contains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void containsReturnsFalseWhenInsufficientOverlap() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 8.0f, 5.0f, matrix, 1.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.contains(tp2);
        Assertions.assertFalse(result);
    }
}