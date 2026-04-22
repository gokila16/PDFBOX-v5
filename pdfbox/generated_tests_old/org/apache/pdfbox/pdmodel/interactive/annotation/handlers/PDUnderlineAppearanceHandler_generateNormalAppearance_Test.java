package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnderline;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDUnderlineAppearanceHandler_generateNormalAppearance_Test {

    private PDAnnotationUnderline annotation;
    private PDUnderlineAppearanceHandler appearanceHandler;

    @BeforeEach
    void setUp() {
        annotation = new PDAnnotationUnderline();
        appearanceHandler = new PDUnderlineAppearanceHandler(annotation);
    }

    @Test
    void testGenerateNormalAppearance() {
        // Act
        appearanceHandler.generateNormalAppearance();

        // Assert
        assertNotNull(annotation, "Annotation should not be null after setup.");
    }
}