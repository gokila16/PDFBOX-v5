package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

class FDFDictionary_getAnnotations_Test {

    private FDFDictionary fdfDictionary;

    @BeforeEach
    void setUp() {
        fdfDictionary = new FDFDictionary();
    }

    @Test
    void testGetAnnotations_ReturnsNull_WhenNoAnnotationsPresent() throws IOException {
        // Act
        List<FDFAnnotation> annotations = fdfDictionary.getAnnotations();

        // Assert
        assertNull(annotations, "Expected annotations list to be null when no annotations are present.");
    }

    @Test
    void testGetAnnotations_ReturnsEmptyList_WhenNoAnnotationsArePresent() throws IOException {
        // Act
        List<FDFAnnotation> annotations = fdfDictionary.getAnnotations();

        // Assert
        assertNotNull(annotations, "Expected annotations list to be not null.");
        assertEquals(0, annotations.size(), "Expected annotations list to be empty when no annotations are present.");
    }
}