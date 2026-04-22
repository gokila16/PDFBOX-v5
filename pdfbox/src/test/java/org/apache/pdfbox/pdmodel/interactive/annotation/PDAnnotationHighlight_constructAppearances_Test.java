package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationHighlight;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDHighlightAppearanceHandler;

public class PDAnnotationHighlight_constructAppearances_Test {

    @Test
    void constructAppearances_defaultHandler_noException() throws Exception {
        PDAnnotationHighlight instance = new PDAnnotationHighlight();
        PDDocument document = new PDDocument();
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    void constructAppearances_customHandler_noException() throws Exception {
        PDAnnotationHighlight instance = new PDAnnotationHighlight();
        PDDocument document = new PDDocument();
        // TODO: Assume PDHighlightAppearanceHandler implements PDAppearanceHandler and its public constructor is callable.
        org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDHighlightAppearanceHandler customHandler = new org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDHighlightAppearanceHandler(instance, document);
        // TODO: Assume PDAnnotationHighlight has a public method setCustomAppearanceHandler(PDAppearanceHandler handler).
        instance.setCustomAppearanceHandler(customHandler);
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}