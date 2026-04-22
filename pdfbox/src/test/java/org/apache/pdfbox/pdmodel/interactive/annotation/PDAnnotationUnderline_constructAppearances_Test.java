package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDAnnotationUnderline_constructAppearances_Test {

    @Test
    void constructAppearancesWithNullCustomHandler() throws Exception {
        // Scenario: Verifies that constructAppearances executes successfully when customAppearanceHandler is null,
        // leading to the internal creation and use of PDUnderlineAppearanceHandler.
        // Covers branches: Branch 1 (true path: customAppearanceHandler == null)

        // Setup:
        PDAnnotationUnderline instance = new PDAnnotationUnderline();
        PDDocument document = new PDDocument();

        // Method calls & Assertions:
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));

        // Clean up document to prevent resource leaks in a real test environment,
        // though not explicitly requested by the plan, it's good practice.
        // document.close(); // This would typically be in an @AfterEach or try-with-resources
    }
}