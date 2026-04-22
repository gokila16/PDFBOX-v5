package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

class FDFJavaScript_getDoc_Test {

    private FDFDocument fdfDocument;

    @BeforeEach
    void setUp() {
        fdfDocument = new FDFDocument();
    }

    @Test
    void testGetDocReturnsNonNull() {
        // Act: Call the method
        Map<String, PDActionJavaScript> result = fdfDocument.getDoc();

        // Assert: Verify that the result is not null
        assertNotNull(result, "Expected getDoc() to return a non-null map.");
    }
}