package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Added import for PDRectangle
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCircleAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationCircle_constructAppearances_Test
{
    @Test
    void constructAppearances_customAppearanceHandlerIsNull_generatesDefaultAppearance() throws Exception
    {
        // Scenario: Verify that when customAppearanceHandler is null, a PDCircleAppearanceHandler is internally created and its appearance generation method is invoked without throwing exceptions.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDAnnotationCircle instance = new PDAnnotationCircle();
        PDDocument document = new PDDocument();
        // Assuming customAppearanceHandler is null by default for a new PDAnnotationCircle instance.
        // The NullPointerException occurs because the PDAnnotationCircle's rectangle (bbox) is null.
        // This needs to be set for the appearance handler to function correctly.
        instance.setRectangle(new PDRectangle(0, 0, 100, 100)); // Fix: Initialize the rectangle (bbox) to prevent NullPointerException

        // Method calls:
        // instance.constructAppearances(PDDocument, document)
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document), "Method should complete without throwing exceptions when customAppearanceHandler is null.");
    }
}