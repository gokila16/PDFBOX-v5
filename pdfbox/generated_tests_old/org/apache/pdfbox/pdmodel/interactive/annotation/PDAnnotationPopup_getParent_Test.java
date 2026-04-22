package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDAnnotationPopup_getParent_Test {

    private PDAnnotationPopup annotationPopup;
    private PDAnnotationMarkup parentAnnotation;

    @BeforeEach
    void setUp() throws IOException {
        // Create a mock PDDocument for testing
        PDDocument document = new PDDocument();
        parentAnnotation = new PDAnnotationMarkup(); // Create a valid PDAnnotationMarkup instance
        
        // Initialize the annotationPopup
        annotationPopup = new PDAnnotationPopup();
        // Assuming that the constructor or a method exists to set the parent
        annotationPopup.setParent(parentAnnotation); // This method needs to exist in PDAnnotationPopup
    }

    @Test
    void testGetParent_ReturnsCorrectParentAnnotation() {
        // Act
        PDAnnotationMarkup retrievedParent = annotationPopup.getParent();

        // Assert
        assertEquals(parentAnnotation, retrievedParent, "The retrieved parent annotation should match the expected parent annotation.");
    }

    @Test
    void testGetParent_ReturnsNull_WhenParentIsNotMarkup() {
        // Arrange
        PDAnnotation nonMarkupParent = new PDAnnotation() {
            // This is a mock implementation of a non-markup annotation
        };
        annotationPopup.setParent(nonMarkupParent); // This method needs to exist in PDAnnotationPopup

        // Act
        PDAnnotationMarkup retrievedParent = annotationPopup.getParent();

        // Assert
        assertNull(retrievedParent, "The retrieved parent annotation should be null when the parent is not of type PDAnnotationMarkup.");
    }

    @Test
    void testGetParent_ReturnsNull_WhenParentIsNull() {
        // Arrange
        annotationPopup.setParent(null); // Simulate a null parent

        // Act
        PDAnnotationMarkup retrievedParent = annotationPopup.getParent();

        // Assert
        assertNull(retrievedParent, "The retrieved parent annotation should be null when the parent is null.");
    }
}