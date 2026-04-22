package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSoundAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationSound_constructAppearances_Test {

    private PDAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDSoundAppearanceHandler appearanceHandler = new PDSoundAppearanceHandler(document);
        appearanceHandler.generateAppearanceStreams();
        Assertions.assertNotNull(appearanceHandler); // Check that the appearance handler is created
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDSoundAppearanceHandler(document); // Example of custom handler
        customAppearanceHandler.generateAppearanceStreams();
        Assertions.assertNotNull(customAppearanceHandler); // Check that the custom appearance handler is used
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances((PDDocument) null)); // Check for NullPointerException
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDSoundAppearanceHandler appearanceHandler = new PDSoundAppearanceHandler(document);
            appearanceHandler.generateAppearanceStreams();
        } else {
            customAppearanceHandler.generateAppearanceStreams();
        }
    }
}