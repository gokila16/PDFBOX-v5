package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDAnnotationFreeText_setRectDifferences_Test {

    private PDAnnotationFreeText annotation;

    @BeforeEach
    void setUp() {
        annotation = new PDAnnotationFreeText();
    }

    @Test
    void testSetRectDifferences_SetsCorrectMargins() {
        // Given
        float leftDifference = 5.0f;
        float topDifference = 10.0f;
        float rightDifference = 15.0f;
        float bottomDifference = 20.0f;

        // When
        annotation.setRectDifferences(leftDifference, topDifference, rightDifference, bottomDifference);

        // Then
        COSArray actualMargins = (COSArray) annotation.getCOSObject().getItem(COSName.RD);
        
        // Extract expected values into an array for comparison
        float[] expectedValues = new float[] { leftDifference, topDifference, rightDifference, bottomDifference };
        float[] actualValues = new float[] {
            ((COSFloat) actualMargins.get(0)).floatValue(),
            ((COSFloat) actualMargins.get(1)).floatValue(),
            ((COSFloat) actualMargins.get(2)).floatValue(),
            ((COSFloat) actualMargins.get(3)).floatValue()
        };

        assertArrayEquals(expectedValues, actualValues, "The margins set in the annotation should match the expected values.");
    }
}