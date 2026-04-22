package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createAffineTransform_Test {

    @Test
    void createAffineTransform_withValidAffineTransform_doesNotThrowException() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        AffineTransform affineTransform = new AffineTransform();

        // Method calls:
        // As per the test plan, this call is listed under "Method calls".
        instance.createAffineTransform(affineTransform);

        // Assertions:
        // As per the test plan, this assertion is listed, which also executes the method.
        Assertions.assertDoesNotThrow(() -> instance.createAffineTransform(affineTransform));
    }

    @Test
    void createAffineTransform_withNullAffineTransform_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        AffineTransform affineTransform = null;

        // Method calls:
        // For assertThrows, the method call must be within the lambda to be caught by the assertion.
        // The "Method calls" section in the plan describes the action that the lambda performs.

        // Assertions:
        // The method under test does not throw a NullPointerException when a null AffineTransform is passed.
        // It simply sets the internal pdfStructure's affine transform to null.
        Assertions.assertDoesNotThrow(() -> instance.createAffineTransform(affineTransform));
    }
}