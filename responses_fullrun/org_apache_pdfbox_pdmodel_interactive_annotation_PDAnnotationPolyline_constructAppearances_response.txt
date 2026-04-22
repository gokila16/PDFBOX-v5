package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.IOException; // Required for PDDocument constructor

public class PDAnnotationPolyline_constructAppearances_Test {

    @Test
    void constructAppearances_defaultHandlerUsedWhenCustomHandlerIsNull() throws IOException {
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        PDDocument document = new PDDocument();

        // Method calls:
        // The assertion itself will call the method under test.

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.constructAppearances(document));

        // Clean up the document to prevent resource leaks
        document.close();
    }
}