package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAnnotationLine_setCaptionHorizontalOffset_Test {

    private PDAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = new PDAnnotationLine();
    }

    @Test
    void testSetCaptionHorizontalOffset_WhenArrayIsNull_ShouldCreateNewArray() {
        // Arrange
        float expectedOffset = 10.5f;

        // Act
        annotationLine.setCaptionHorizontalOffset(expectedOffset);

        // Assert
        COSArray cosArray = annotationLine.getCOSObject().getCOSArray(COSName.CO);
        assertEquals(expectedOffset, ((COSFloat) cosArray.get(0)).floatValue(), "The horizontal offset should be set correctly in the new COSArray.");
    }

    @Test
    void testSetCaptionHorizontalOffset_WhenArrayExists_ShouldUpdateOffset() {
        // Arrange
        float initialOffset = 5.0f;
        annotationLine.setCaptionHorizontalOffset(initialOffset); // Set initial offset
        float newOffset = 15.0f;

        // Act
        annotationLine.setCaptionHorizontalOffset(newOffset);

        // Assert
        COSArray cosArray = annotationLine.getCOSObject().getCOSArray(COSName.CO);
        assertEquals(newOffset, ((COSFloat) cosArray.get(0)).floatValue(), "The horizontal offset should be updated correctly in the existing COSArray.");
    }
}