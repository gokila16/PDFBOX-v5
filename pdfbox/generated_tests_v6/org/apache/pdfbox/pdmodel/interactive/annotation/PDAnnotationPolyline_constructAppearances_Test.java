package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolylineAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationPolyline_constructAppearances_Test {

    private PDPolylineAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDPolylineAppearanceHandler appearanceHandler = new PDPolylineAppearanceHandler(this, document);
        appearanceHandler.generateNormalAppearance();
        // Assert that the appearance streams were generated correctly (specific assertions depend on the implementation details).
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDPolylineAppearanceHandler(this, document);
        customAppearanceHandler.generateNormalAppearance();
        // Assert that the appearance streams were generated correctly (specific assertions depend on the implementation details).
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances(null));
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDPolylineAppearanceHandler appearanceHandler = new PDPolylineAppearanceHandler(this, document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }
}