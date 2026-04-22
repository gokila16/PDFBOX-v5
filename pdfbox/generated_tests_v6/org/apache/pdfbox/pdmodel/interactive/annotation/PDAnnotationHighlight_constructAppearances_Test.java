package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDHighlightAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationHighlight_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationHighlight instance = new PDAnnotationHighlight(); // This line needs correction
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationHighlight instance = new PDAnnotationHighlight(); // This line needs correction
        PDHighlightAppearanceHandler customAppearanceHandler = new PDHighlightAppearanceHandler(instance, document);
        instance.setCustomAppearanceHandler(customAppearanceHandler);
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDAnnotationHighlight instance = new PDAnnotationHighlight(); // This line needs correction
        Assertions.assertThrows(NullPointerException.class, () -> instance.constructAppearances(null));
    }
}