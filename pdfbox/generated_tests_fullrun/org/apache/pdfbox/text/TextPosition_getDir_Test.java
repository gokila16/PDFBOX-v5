package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.font.PDFont; // Added import for PDFont

public class TextPosition_getDir_Test {

    @Test
    public void getDirReturnsZeroForIdentityMatrix() throws Exception {
        // Scenario: Verifies that getDir() returns 0.0f when the text matrix represents an identity transformation.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Matrix textMatrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void getDirReturns180ForNegativeScaleMatrix() throws Exception {
        // Scenario: Verifies that getDir() returns 180.0f when the text matrix represents a 180-degree rotation (negative scale).
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        Matrix textMatrix = new Matrix(-1.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(180.0f, result, 0.001f);
    }

    @Test
    public void getDirReturns90For90DegreeRotationMatrix() throws Exception {
        // Scenario: Verifies that getDir() returns 90.0f when the text matrix represents a 90-degree rotation.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup:
        Matrix textMatrix = new Matrix(0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 0.0f); // cos 90, sin 90, -sin 90, cos 90
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(90.0f, result, 0.001f);
    }

    @Test
    public void getDirReturns270For270DegreeRotationMatrix() throws Exception {
        // Scenario: Verifies that getDir() returns 270.0f when the text matrix represents a 270-degree rotation.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4, Branch 5
        // Setup:
        Matrix textMatrix = new Matrix(0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 0.0f); // cos 270, sin 270, -sin 270, cos 270
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(270.0f, result, 0.001f);
    }

    @Test
    public void getDirReturnsZeroForUnsupportedAngleMatrix() throws Exception {
        // Scenario: Verifies that getDir() returns 0.0f by default when the text matrix represents an unsupported angle (e.g., 45 degrees).
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4, Branch 5, Branch 6
        // Setup:
        // Matrix for 45-degree rotation: cos 45, sin 45, -sin 45, cos 45
        float cos45 = (float) Math.cos(Math.toRadians(45));
        float sin45 = (float) Math.sin(Math.toRadians(45));
        Matrix textMatrix = new Matrix(cos45, sin45, -sin45, cos45, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        // Method calls:
        float result = instance.getDir();
        // Assertions:
        Assertions.assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void getDirReturnsCachedValueAfterFirstCall() throws Exception {
        // Scenario: Verifies that getDir() returns the cached direction value on subsequent calls without recalculation.
        // Covers branches: Branch 1
        // Setup:
        Matrix textMatrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, textMatrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[])null, (PDFont)null, 0.0f, 0);
        float firstResult = instance.getDir(); // First call calculates and caches
        // Method calls:
        float secondResult = instance.getDir(); // Second call should return cached value
        // Assertions:
        Assertions.assertEquals(0.0f, firstResult, 0.001f);
        Assertions.assertEquals(firstResult, secondResult, 0.001f);
    }
}