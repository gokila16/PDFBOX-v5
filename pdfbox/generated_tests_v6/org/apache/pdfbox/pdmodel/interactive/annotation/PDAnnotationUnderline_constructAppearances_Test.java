package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDUnderlineAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDAnnotationUnderline_constructAppearances_Test {

    @Test
    public void constructAppearancesWithDefaultHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationUnderline instance = new PDAnnotationUnderline(); // This line needs to be corrected
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithCustomHandler() throws IOException {
        PDDocument document = new PDDocument();
        PDAnnotationUnderline instance = new PDAnnotationUnderline(); // This line needs to be corrected
        // TODO: Initialize customAppearanceHandler with a valid instance
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));
    }

    @Test
    public void constructAppearancesWithNullDocument() throws Exception {
        PDAnnotationUnderline instance = new PDAnnotationUnderline(); // This line needs to be corrected
        Assertions.assertThrows(NullPointerException.class, () -> instance.constructAppearances(null));
    }
}