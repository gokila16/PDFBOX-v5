package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquareCircle;

public class PDAnnotationSquareCircle_setRectDifferences_Test {

    @Test
    public void setRectDifferences_positiveValues() throws Exception {
        // Setup:
        PDAnnotationSquareCircle instance = new PDAnnotationCircle();
        float differenceLeft = 10.5f;
        float differenceTop = 20.0f;
        float differenceRight = 5.2f;
        float differenceBottom = 15.8f;
        float[] expectedDifferences = {10.5f, 20.0f, 5.2f, 15.8f};
        float delta = 0.0001f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        float[] actualDifferences = instance.getRectDifferences();

        // Assertions:
        Assertions.assertArrayEquals(expectedDifferences, actualDifferences, delta);
    }

    @Test
    public void setRectDifferences_zeroValues() throws Exception {
        // Setup:
        PDAnnotationSquareCircle instance = new PDAnnotationCircle();
        float differenceLeft = 0.0f;
        float differenceTop = 0.0f;
        float differenceRight = 0.0f;
        float differenceBottom = 0.0f;
        float[] expectedDifferences = {0.0f, 0.0f, 0.0f, 0.0f};
        float delta = 0.0001f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        float[] actualDifferences = instance.getRectDifferences();

        // Assertions:
        Assertions.assertArrayEquals(expectedDifferences, actualDifferences, delta);
    }

    @Test
    public void setRectDifferences_negativeValues() throws Exception {
        // Setup:
        PDAnnotationSquareCircle instance = new PDAnnotationCircle();
        float differenceLeft = -5.0f;
        float differenceTop = -10.0f;
        float differenceRight = -2.5f;
        float differenceBottom = -7.5f;
        float[] expectedDifferences = {-5.0f, -10.0f, -2.5f, -7.5f};
        float delta = 0.0001f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        float[] actualDifferences = instance.getRectDifferences();

        // Assertions:
        Assertions.assertArrayEquals(expectedDifferences, actualDifferences, delta);
    }
}