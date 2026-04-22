package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDStrikeoutAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDAnnotationStrikeout_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationStrikeout instance = new PDAnnotationStrikeout();
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationStrikeout instance = new PDAnnotationStrikeout();
        PDStrikeoutAppearanceHandler customAppearanceHandler = new PDStrikeoutAppearanceHandler(instance, document);
        instance.customAppearanceHandler = customAppearanceHandler; // Assuming PDStrikeoutAppearanceHandler is a valid custom handler
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDAnnotationStrikeout instance = new PDAnnotationStrikeout();
        Assertions.assertThrows(NullPointerException.class, () -> instance.constructAppearances(null));
    }
}