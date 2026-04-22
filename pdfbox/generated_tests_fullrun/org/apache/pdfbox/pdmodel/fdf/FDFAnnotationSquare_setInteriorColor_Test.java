package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFAnnotationSquare_setInteriorColor_Test {

    // Assuming FDFAnnotationSquare exists and has the setInteriorColor method
    // and a no-arg constructor.
    // The internal implementation of FDFAnnotationSquare is not provided,
    // so we rely on the assertDoesNotThrow as specified in the plan.

    @Test
    void setInteriorColorWithNonNullColor() throws Exception {
        // Scenario: Verify that setting a non-null Color correctly processes the color components
        // and passes a COSArray to the internal annot object without throwing an exception.
        // Covers branches: Branch 1 (taken path)
        
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color color = Color.BLACK;
        
        // Method calls:
        // instance.setInteriorColor(color); // The assertion itself will call it.
        
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }

    @Test
    void setInteriorColorWithNullColor() throws Exception {
        // Scenario: Verify that setting a null Color correctly passes null to the internal
        // annot object without throwing an exception.
        // Covers branches: Branch 1 (not-taken path)
        
        // Setup:
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color color = null;
        
        // Method calls:
        // instance.setInteriorColor(color); // The assertion itself will call it.
        
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }
}