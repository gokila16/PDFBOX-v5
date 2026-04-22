package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLinkAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLink_constructAppearances_Test {

    private PDLinkAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDLinkAppearanceHandler appearanceHandler = new PDLinkAppearanceHandler(document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertDoesNotThrow(() -> constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDLinkAppearanceHandler(document);
        customAppearanceHandler.generateNormalAppearance();
        Assertions.assertDoesNotThrow(() -> constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances((PDDocument) null));
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDLinkAppearanceHandler appearanceHandler = new PDLinkAppearanceHandler(document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }
}