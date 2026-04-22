package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolylineAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPolyline_constructAppearances_Test {

    @Test
    void constructAppearancesWithDefaultHandler() throws Exception {
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        PDDocument document = new PDDocument();
        // The customAppearanceHandler field is assumed to be null by default after construction.

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    void constructAppearancesWithCustomHandler() throws Exception {
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        PDDocument document = new PDDocument();
        PDPolylineAppearanceHandler customHandler = new PDPolylineAppearanceHandler(instance, document);
        // Assuming PDAnnotationPolyline has a public setter for customAppearanceHandler.
        // This is necessary to cover Branch 2 as per the problem constraints.
        instance.setCustomAppearanceHandler((PDAppearanceHandler) customHandler);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}