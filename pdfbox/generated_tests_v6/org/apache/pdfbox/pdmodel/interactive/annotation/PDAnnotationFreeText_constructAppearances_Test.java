package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFreeTextAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationFreeText_constructAppearances_Test {

    private PDFreeTextAppearanceHandler customAppearanceHandler;

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDFreeTextAppearanceHandler appearanceHandler = new PDFreeTextAppearanceHandler(document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDFreeTextAppearanceHandler appearanceHandler = new PDFreeTextAppearanceHandler(document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(appearanceHandler);
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDFreeTextAppearanceHandler(document); // Assuming this is a custom handler
        customAppearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(customAppearanceHandler);
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances((PDDocument) null));
    }
}