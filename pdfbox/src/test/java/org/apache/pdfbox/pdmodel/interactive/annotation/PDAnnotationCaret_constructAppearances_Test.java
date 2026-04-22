package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCaretAppearanceHandler;

public class PDAnnotationCaret_constructAppearances_Test {

    @Test
    void constructAppearances_customAppearanceHandlerIsNull() throws Exception {
        // Setup:
        PDAnnotationCaret instance = new PDAnnotationCaret();
        PDDocument document = new PDDocument();
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    void constructAppearances_customAppearanceHandlerIsNotNull() throws Exception {
        // Setup:
        PDAnnotationCaret instance = new PDAnnotationCaret();
        PDDocument document = new PDDocument();
        // Set the protected field customAppearanceHandler to a concrete instance
        instance.customAppearanceHandler = new PDCaretAppearanceHandler(instance, document);
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}