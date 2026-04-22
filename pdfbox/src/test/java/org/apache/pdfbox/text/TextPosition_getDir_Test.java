package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.text.TextPosition;

class TextPosition_getDir_Test {

    @Test
    void getDirReturns0DegreesForIdentityMatrix() throws Exception {
        // Scenario: Verifies that getDir returns 0 degrees when the text matrix represents a 0-degree orientation.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Matrix matrix = new Matrix(10.0f, 0.0f, 0.0f, 10.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(0.0f, result, 0.0f);
    }

    @Test
    void getDirReturns180DegreesForFlippedMatrix() throws Exception {
        // Scenario: Verifies that getDir returns 180 degrees when the text matrix represents a 180-degree orientation.
        // Covers branches: Branch 1, Branch 3
        // Setup:
        Matrix matrix = new Matrix(-10.0f, 0.0f, 0.0f, -10.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(180.0f, result, 0.0f);
    }

    @Test
    void getDirReturns90DegreesForRotatedMatrix() throws Exception {
        // Scenario: Verifies that getDir returns 90 degrees when the text matrix represents a 90-degree orientation.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        Matrix matrix = new Matrix(0.0f, 10.0f, -10.0f, 0.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(90.0f, result, 0.0f);
    }

    @Test
    void getDirReturns270DegreesForRotatedMatrix() throws Exception {
        // Scenario: Verifies that getDir returns 270 degrees when the text matrix represents a 270-degree orientation.
        // Covers branches: Branch 1, Branch 5
        // Setup:
        Matrix matrix = new Matrix(0.0f, -10.0f, 10.0f, 0.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(270.0f, result, 0.0f);
    }

    @Test
    void getDirReturns0DegreesForUnsupportedMatrix() throws Exception {
        // Scenario: Verifies that getDir returns 0 degrees as a default when the text matrix does not match any supported orientation.
        // Covers branches: Branch 1, Branch 6
        // Setup:
        Matrix matrix = new Matrix(10.0f, 10.0f, 0.0f, 10.0f, 0.0f, 0.0f); // Skewed matrix
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(0.0f, result, 0.0f);
    }

    @Test
    void getDirReturnsCachedValueOnSecondCall() throws Exception {
        // Scenario: Verifies that getDir returns the cached direction on subsequent calls without re-calculating.
        // Covers branches: Branch 1
        // Setup:
        Matrix matrix = new Matrix(10.0f, 0.0f, 0.0f, 10.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        float firstResult = instance.getDir();
        float secondResult = instance.getDir();
        // Assertions:
        Assertions.assertEquals(0.0f, firstResult, 0.0f);
        Assertions.assertEquals(firstResult, secondResult, 0.0f);
    }
}