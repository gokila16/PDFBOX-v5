package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAnnotationCaret_setRectDifferences_Test {

    private PDAnnotationCaret annotationCaret;

    @BeforeEach
    void setUp() {
        annotationCaret = new PDAnnotationCaret();
    }

    @Test
    void testSetRectDifferences() {
        // Given
        float leftDifference = 5.0f;
        float topDifference = 10.0f;
        float rightDifference = 15.0f;
        float bottomDifference = 20.0f;

        // When
        annotationCaret.setRectDifferences(leftDifference, topDifference, rightDifference, bottomDifference);

        // Then
        COSArray margins = (COSArray) annotationCaret.getCOSObject().getDictionaryObject(COSName.RD);
        assertEquals(4, margins.size(), "Margins array should contain 4 elements.");
        assertEquals(leftDifference, ((COSFloat) margins.get(0)).floatValue(), "Left difference should match.");
        assertEquals(topDifference, ((COSFloat) margins.get(1)).floatValue(), "Top difference should match.");
        assertEquals(rightDifference, ((COSFloat) margins.get(2)).floatValue(), "Right difference should match.");
        assertEquals(bottomDifference, ((COSFloat) margins.get(3)).floatValue(), "Bottom difference should match.");
    }
}