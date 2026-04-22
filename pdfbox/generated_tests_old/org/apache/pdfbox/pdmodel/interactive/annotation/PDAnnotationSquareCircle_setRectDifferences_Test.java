package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAnnotationSquareCircle_setRectDifferences_Test {

    private TestPDAnnotationSquareCircle annotation;

    @BeforeEach
    void setUp() {
        annotation = new TestPDAnnotationSquareCircle();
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
        COSArray expectedMargins = new COSArray();
        expectedMargins.add(new COSFloat(leftDifference));
        expectedMargins.add(new COSFloat(topDifference));
        expectedMargins.add(new COSFloat(rightDifference));
        expectedMargins.add(new COSFloat(bottomDifference));

        COSArray actualMargins = (COSArray) annotation.getCOSObject().getItem(COSName.RD);
        
        assertEquals(expectedMargins, actualMargins, "The margins set in the annotation should match the expected values.");
    }

    // Minimal subclass for testing purposes
    private static class TestPDAnnotationSquareCircle extends PDAnnotationSquareCircle {
        // Implement the abstract method constructAppearances
        @Override
        protected void constructAppearances() {
            // No implementation needed for this test
        }

        // Override getSubtype() is not necessary since it's final in the superclass
    }
}