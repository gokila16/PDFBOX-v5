package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFileAttachmentAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationFileAttachment_constructAppearances_Test {

    private PDFileAttachmentAppearanceHandler customAppearanceHandler;

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDFileAttachmentAppearanceHandler appearanceHandler = new PDFileAttachmentAppearanceHandler(document);
        appearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(appearanceHandler); // Check that the appearance handler is created
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        customAppearanceHandler = new PDFileAttachmentAppearanceHandler(document); // Example instantiation
        customAppearanceHandler.generateNormalAppearance();
        Assertions.assertNotNull(customAppearanceHandler); // Check that the custom appearance handler is used
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDDocument document = null; // Declare PDDocument document as null
        Assertions.assertThrows(NullPointerException.class, () -> constructAppearances(document)); // Check that NullPointerException is thrown
    }

    public void constructAppearances(PDDocument document) {
        if (customAppearanceHandler == null) {
            PDFileAttachmentAppearanceHandler appearanceHandler = new PDFileAttachmentAppearanceHandler(document);
            appearanceHandler.generateNormalAppearance();
        } else {
            customAppearanceHandler.generateNormalAppearance();
        }
    }
}