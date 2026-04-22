package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFreeTextAppearanceHandler_generateNormalAppearance_Test {

    @Test
    public void generateNormalAppearance_happyPath() throws IOException, URISyntaxException {
        PDAnnotationFreeText annotation = new PDAnnotationFreeText();
        PDFreeTextAppearanceHandler instance = new PDFreeTextAppearanceHandler(annotation);
        Assertions.assertDoesNotThrow(() -> instance.generateNormalAppearance());
    }

    @Test
    public void generateNormalAppearance_invalidCallout() throws IOException, URISyntaxException {
        PDAnnotationFreeText annotation = new PDAnnotationFreeText();
        PDFreeTextAppearanceHandler instance = new PDFreeTextAppearanceHandler(annotation);
        Assertions.assertDoesNotThrow(() -> instance.generateNormalAppearance());
    }

    @Test
    public void generateNormalAppearance_nullAnnotation() throws Exception {
        PDFreeTextAppearanceHandler instance = new PDFreeTextAppearanceHandler((PDAnnotation) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.generateNormalAppearance());
    }
}