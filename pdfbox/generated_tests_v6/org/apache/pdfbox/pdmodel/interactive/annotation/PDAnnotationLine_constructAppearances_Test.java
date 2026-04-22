package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLineAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationLine_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDLineAppearanceHandler appearanceHandler = new PDLineAppearanceHandler(null, document);
        Assertions.assertDoesNotThrow(() -> appearanceHandler.generateNormalAppearance());
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAppearanceHandler customAppearanceHandler = new PDAppearanceHandler() {
            @Override
            public void generateAppearanceStreams() {
                // Custom implementation for testing
            }

            @Override
            public void generateDownAppearance() {
                // Implementing the abstract method
            }
        };
        Assertions.assertDoesNotThrow(() -> customAppearanceHandler.generateAppearanceStreams());
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDAnnotationLine.constructAppearances((PDDocument) null));
    }
}