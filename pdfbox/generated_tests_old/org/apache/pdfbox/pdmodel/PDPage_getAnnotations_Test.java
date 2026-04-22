package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MockAnnotationFilter implements AnnotationFilter {
    @Override
    public boolean accept(PDAnnotation annotation) {
        // Accept all annotations for testing purposes
        return true;
    }
}

public class PDPage_getAnnotations_Test {

    private PDPage testPage;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a mock PDPage with annotations for testing
        testPage = new PDPage();
        COSArray annotationsArray = new COSArray();
        
        // Add mock annotations to the page
        annotationsArray.add(new COSBase() { /* Mock implementation */ });
        annotationsArray.add(new COSBase() { /* Mock implementation */ });
        
        testPage.getCOSObject().setItem(COSName.ANNOTS, annotationsArray);
    }

    @Test
    public void testGetAnnotations_WithValidFilter_ReturnsAllAnnotations() throws IOException {
        // Arrange
        MockAnnotationFilter annotationFilter = new MockAnnotationFilter();

        // Act
        List<PDAnnotation> annotations = testPage.getAnnotations(annotationFilter);

        // Assert
        assertEquals(2, annotations.size(), "Expected 2 annotations to be returned.");
    }

    @Test
    public void testGetAnnotations_WithEmptyAnnotations_ReturnsEmptyList() throws IOException {
        // Arrange
        testPage.getCOSObject().setItem(COSName.ANNOTS, new COSArray()); // Set empty annotations
        MockAnnotationFilter annotationFilter = new MockAnnotationFilter();

        // Act
        List<PDAnnotation> annotations = testPage.getAnnotations(annotationFilter);

        // Assert
        assertEquals(0, annotations.size(), "Expected no annotations to be returned.");
    }

    @Test
    public void testGetAnnotations_WithNullAnnotations_ReturnsEmptyList() throws IOException {
        // Arrange
        testPage.getCOSObject().setItem(COSName.ANNOTS, null); // Set null annotations
        MockAnnotationFilter annotationFilter = new MockAnnotationFilter();

        // Act
        List<PDAnnotation> annotations = testPage.getAnnotations(annotationFilter);

        // Assert
        assertEquals(0, annotations.size(), "Expected no annotations to be returned when ANNOTS is null.");
    }
}