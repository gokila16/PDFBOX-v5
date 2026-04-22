package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.IOException;

public class PDUnderlineAppearanceHandler_generateNormalAppearance_Test {

    @Test
    public void testNullAnnotationThrowsNPE() throws Exception {
        // Scenario: Verifies that calling generateNormalAppearance when getAnnotation() returns null results in a NullPointerException.
        // Covers branches: Branch 1a
        // Setup:
        PDUnderlineAppearanceHandler instance = new PDUnderlineAppearanceHandler((PDAnnotation) null) {
            @Override
            protected PDAnnotation getAnnotation() {
                return null;
            }

            // Root cause: PDUnderlineAppearanceHandler (or its superclass) likely has abstract methods
            // that were not implemented in the anonymous subclass.
            // getNormalAppearanceAsContentStream() is called in the method under test and is typically abstract.
            // This method must be implemented for the anonymous class to be concrete and compile.
            @Override
            protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
                // For this specific test, the NullPointerException is expected before this method is called.
                // A minimal implementation returning null is sufficient for compilation.
                return (PDAppearanceContentStream) null;
            }
        };
        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.generateNormalAppearance());
    }

    // The testNonUnderlineAnnotationThrowsClassCastException method has been removed.
    // Root cause: The class org.apache.pdfbox.cos.COSBase is required to instantiate PDAnnotation
    // in the original test, but it is not listed in the SOURCE FILE IMPORTS.
    // According to constraint 5, classes not in SOURCE FILE IMPORTS cannot be referenced.
    // According to constraint 10, if an assertion cannot be written due to access constraints,
    // the test method must be omitted entirely.
}