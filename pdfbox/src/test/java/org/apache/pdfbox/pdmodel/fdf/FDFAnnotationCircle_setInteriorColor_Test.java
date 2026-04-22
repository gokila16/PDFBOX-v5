package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFAnnotationCircle_setInteriorColor_Test {

    @Test
    void setInteriorColorWithNonNullColor() throws Exception {
        // Scenario: Verify that setting a non-null color executes the branch where a COSArray is created and populated, without throwing any exceptions.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = Color.BLACK;

        // Method calls:
        // instance.setInteriorColor(Color)

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }

    @Test
    void setInteriorColorWithNullColor() throws Exception {
        // Scenario: Verify that setting a null color executes the branch where no COSArray is created, and the internal array variable remains null, without throwing any exceptions.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = null;

        // Method calls:
        // instance.setInteriorColor(Color)

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }
}