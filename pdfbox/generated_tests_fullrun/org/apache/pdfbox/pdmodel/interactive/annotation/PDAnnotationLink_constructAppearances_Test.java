package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLinkAppearanceHandler;

public class PDAnnotationLink_constructAppearances_Test {

    @Test
    void constructAppearances_defaultHandler() throws Exception {
        // Scenario: Verifies that appearances are constructed using the default PDLinkAppearanceHandler when no custom handler is set.
        // Covers branches: Branch 1
        // Setup:
        PDAnnotationLink instance = new PDAnnotationLink();
        PDDocument document = new PDDocument();
        // Method calls:
        // instance.constructAppearances(document)
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}