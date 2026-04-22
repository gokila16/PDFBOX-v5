package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCaretAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationCaret_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationCaret instance = new PDAnnotationCaret();
        instance.constructAppearances(document);
        Assertions.assertNotNull(instance.getCustomAppearanceHandler());
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationCaret instance = new PDAnnotationCaret();
        PDAppearanceHandler customAppearanceHandler = new PDAppearanceHandler() {
            @Override
            public void generateAppearanceStreams() {
                // Custom implementation
            }
        };
        instance.setCustomAppearanceHandler(customAppearanceHandler);
        instance.constructAppearances(document);
        Assertions.assertEquals(customAppearanceHandler, instance.getCustomAppearanceHandler());
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDAnnotationCaret instance = new PDAnnotationCaret();
        Assertions.assertThrows(NullPointerException.class, () -> instance.constructAppearances(null));
    }
}