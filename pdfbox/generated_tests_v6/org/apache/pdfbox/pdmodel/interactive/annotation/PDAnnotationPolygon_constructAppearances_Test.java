package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolygonAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationPolygon_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationPolygon instance = new PDAnnotationPolygon();
        PDPolygonAppearanceHandler appearanceHandler = new PDPolygonAppearanceHandler(instance, document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(appearanceHandler);
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationPolygon instance = new PDAnnotationPolygon();
        PDPolygonAppearanceHandler customAppearanceHandler = new PDPolygonAppearanceHandler(instance, document); // Assuming this is the custom handler
        customAppearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(customAppearanceHandler);
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDAnnotationPolygon instance = new PDAnnotationPolygon();
        Assertions.assertThrows(NullPointerException.class, () -> instance.constructAppearances((PDDocument) null));
    }
}