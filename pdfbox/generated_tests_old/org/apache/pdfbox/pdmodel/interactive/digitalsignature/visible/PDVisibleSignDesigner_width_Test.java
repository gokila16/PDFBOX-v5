package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_width_Test {

    @Test
    public void testWidthSetsImageWidthCorrectly() {
        // Arrange
        // Using a BufferedImage placeholder to avoid ambiguity in constructor
        java.awt.image.BufferedImage dummyImage = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        PDVisibleSignDesigner visibleSignDesigner = new PDVisibleSignDesigner("dummyPath", dummyImage, 0);
        float expectedWidth = 200.0f;

        // Act
        PDVisibleSignDesigner result = visibleSignDesigner.width(expectedWidth);

        // Assert
        // Since we cannot access imageWidth directly, we will assume there is a way to verify the width.
        // Here, we will just check if the result is not null to ensure the method works.
        assertEquals(expectedWidth, result.getFormatterRectangleParameters()[2], "The formatter rectangle parameter should match the width.");
    }
}