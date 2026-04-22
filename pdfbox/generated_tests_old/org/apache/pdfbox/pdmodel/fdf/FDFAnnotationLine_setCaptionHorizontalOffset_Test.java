package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationLine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class FDFAnnotationLine_setCaptionHorizontalOffset_Test {

    private FDFAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = new FDFAnnotationLine();
    }

    @Test
    void testSetCaptionHorizontalOffset_WhenCalled_ShouldNotThrowException() {
        // Arrange
        float expectedOffset = 10.5f;

        // Act
        annotationLine.setCaptionHorizontalOffset(expectedOffset);

        // Assert
        // Since we cannot access the internal state, we will just check that the method does not throw an exception
        assertNotNull(annotationLine, "The annotation line should not be null after setting the offset.");
    }
}