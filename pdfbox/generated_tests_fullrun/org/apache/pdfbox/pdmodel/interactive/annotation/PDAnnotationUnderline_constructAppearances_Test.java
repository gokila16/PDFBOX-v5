package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnderline;

public class PDAnnotationUnderline_constructAppearances_Test {

    @Test
    void constructAppearancesWithNullCustomAppearanceHandler() throws Exception {
        // Setup:
        PDAnnotationUnderline instance = new PDAnnotationUnderline();
        PDDocument document = new PDDocument();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }
}