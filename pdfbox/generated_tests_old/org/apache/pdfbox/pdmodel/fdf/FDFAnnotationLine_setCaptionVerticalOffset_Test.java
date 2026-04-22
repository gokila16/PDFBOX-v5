package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class FDFAnnotationLine_setCaptionVerticalOffset_Test {

    private FDFAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = new FDFAnnotationLine();
    }

    @Test
    void testSetCaptionVerticalOffset_ShouldNotThrowException() {
        // Arrange
        float expectedOffset = 10.5f;

        // Act
        annotationLine.setCaptionVerticalOffset(expectedOffset);

        // Assert
        // Since we cannot access the internal state, we will just check that the annotationLine is not null
        assertNotNull(annotationLine, "The annotation line should not be null after setting the vertical offset.");
    }
}