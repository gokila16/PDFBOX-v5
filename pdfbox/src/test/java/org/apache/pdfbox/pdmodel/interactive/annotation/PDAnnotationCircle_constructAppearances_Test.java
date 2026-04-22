package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCircleAppearanceHandler;

public class PDAnnotationCircle_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws Exception {
        // Setup:
        PDAnnotationCircle instance = new PDAnnotationCircle();
        PDDocument document = new PDDocument();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> {
            // Method calls:
            instance.constructAppearances(document);
        });
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws Exception {
        // Setup:
        PDAnnotationCircle instance = new PDAnnotationCircle();
        PDDocument document = new PDDocument();
        // Assumption: 'customAppearanceHandler' is a public field of PDAnnotationCircle.
        // If 'customAppearanceHandler' is not public or does not have a public setter, this branch is untestable under the given constraints.
        PDCircleAppearanceHandler customHandler = new PDCircleAppearanceHandler(instance, document);
        instance.customAppearanceHandler = customHandler;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> {
            // Method calls:
            instance.constructAppearances(document);
        });
    }
}