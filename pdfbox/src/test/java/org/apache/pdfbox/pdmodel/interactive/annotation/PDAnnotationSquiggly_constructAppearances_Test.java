package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSquigglyAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

class PDAnnotationSquiggly_constructAppearances_Test {

    @Test
    void constructAppearancesWithNullCustomAppearanceHandler() throws Exception {
        PDAnnotationSquiggly instance = new PDAnnotationSquiggly();
        PDDocument document = new PDDocument();
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}