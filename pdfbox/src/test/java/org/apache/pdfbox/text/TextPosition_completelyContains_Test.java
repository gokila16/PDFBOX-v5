package org.apache.pdfbox.text;

import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TextPosition_completelyContains_Test {

    @Test
    void tp2CompletelyContained() throws Exception {
        // Scenario: Verifies that the method returns true when the parameter TextPosition is entirely within the receiver's bounding box.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 15.0f, 15.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void tp2StartsLeftOfThis() throws Exception {
        // Scenario: Verifies that the method returns false when the parameter TextPosition starts to the left of the receiver.
        // Covers branches: Branch 1
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 5.0f, 15.0f, new Matrix(), 10.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void tp2EndsRightOfThis() throws Exception {
        // Scenario: Verifies that the method returns false when the parameter TextPosition ends to the right of the receiver.
        // Covers branches: Branch 1
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 15.0f, 15.0f, new Matrix(), 20.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void tp2StartsAboveThis() throws Exception {
        // Scenario: Verifies that the method returns false when the parameter TextPosition starts above the receiver.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 15.0f, 5.0f, new Matrix(), 5.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void tp2EndsBelowThis() throws Exception {
        // Scenario: Verifies that the method returns false when the parameter TextPosition ends below the receiver.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 15.0f, 15.0f, new Matrix(), 5.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void tp2IsIdentical() throws Exception {
        // Scenario: Verifies that the method returns true when the parameter TextPosition is identical to the receiver.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        // Method calls:
        boolean result = instance.completelyContains(tp2);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void tp2IsNullThrowsNPE() throws Exception {
        // Scenario: Verifies that calling the method with a null TextPosition parameter throws a NullPointerException.
        // Covers branches: None (tests robustness before branch execution)
        // Setup:
        // Corrected TextPosition constructor: width and height parameters should be the actual dimensions.
        TextPosition instance = new TextPosition(0, 10.0f, 10.0f, new Matrix(), 20.0f, 20.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (org.apache.pdfbox.pdmodel.font.PDFont) null, 0.0f, 0);
        TextPosition tp2 = null;
        // Method calls:
        // No direct method call, assertion handles the call
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.completelyContains(tp2));
    }
}