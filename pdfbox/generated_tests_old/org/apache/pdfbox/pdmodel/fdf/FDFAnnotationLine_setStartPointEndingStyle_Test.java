package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.common.COSArray; // Ensure this class exists in the correct package
import org.apache.pdfbox.pdmodel.common.COSName; // Ensure this class exists in the correct package
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class FDFAnnotationLine_setStartPointEndingStyle_Test {

    private FDFAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = new FDFAnnotationLine();
    }

    @Test
    void testSetStartPointEndingStyle_WithValidStyle() {
        // Arrange
        String style = "CustomStyle";

        // Act
        annotationLine.setStartPointEndingStyle(style);

        // Assert
        // Check if the line ending array is not null after setting the style
        COSArray lineEndingArray = annotationLine.getCOSArray(COSName.getPDFName("LE"));
        assertNotNull(lineEndingArray, "The line ending array should not be null after setting a style.");
    }

    @Test
    void testSetStartPointEndingStyle_WithNullStyle() {
        // Act
        annotationLine.setStartPointEndingStyle(null);

        // Assert
        // Check if the line ending array is not null after setting a null style
        COSArray lineEndingArray = annotationLine.getCOSArray(COSName.getPDFName("LE"));
        assertNotNull(lineEndingArray, "The line ending array should not be null when null is provided.");
    }
}