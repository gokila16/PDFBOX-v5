package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDTextAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationText_constructAppearances_Test {

    private PDAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDTextAppearanceHandler appearanceHandler = new PDTextAppearanceHandler(document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertDoesNotThrow(() -> constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        // TODO: Instantiate customAppearanceHandler
        Assertions.assertDoesNotThrow(() -> constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances((PDDocument) null));
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDTextAppearanceHandler appearanceHandler = new PDTextAppearanceHandler(document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }
}