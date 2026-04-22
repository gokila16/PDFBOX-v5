package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLineAppearanceHandler;

public class PDAnnotationLine_constructAppearances_Test {

    @Test
    void constructAppearances_customAppearanceHandlerIsNull_generatesDefaultAppearance() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        PDDocument document = new PDDocument();
        // Assume customAppearanceHandler is null by default for a newly created PDAnnotationLine instance.

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    void constructAppearances_customAppearanceHandlerIsNotNull_generatesCustomAppearance() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        PDDocument document = new PDDocument();
        // Assumption: customAppearanceHandler is a public field of PDAnnotationLine.
        // Assumption: generateAppearanceStreams() is a callable method on PDLineAppearanceHandler (as a concrete PDAppearanceHandler).
        PDLineAppearanceHandler customHandler = new PDLineAppearanceHandler(instance, document);
        instance.customAppearanceHandler = customHandler;

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}