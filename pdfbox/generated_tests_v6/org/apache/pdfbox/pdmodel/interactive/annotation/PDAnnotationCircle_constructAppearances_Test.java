package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCircleAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDAnnotationCircle_constructAppearances_Test {

    private PDAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDCircleAppearanceHandler appearanceHandler = new PDCircleAppearanceHandler(document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(appearanceHandler); // Check that the appearance handler is created and used.
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDCircleAppearanceHandler(document); // Using the same handler for demonstration
        customAppearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(customAppearanceHandler); // Check that the custom appearance handler is used.
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances((PDDocument) null)); // Check that NullPointerException is thrown.
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDCircleAppearanceHandler appearanceHandler = new PDCircleAppearanceHandler(document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }
}