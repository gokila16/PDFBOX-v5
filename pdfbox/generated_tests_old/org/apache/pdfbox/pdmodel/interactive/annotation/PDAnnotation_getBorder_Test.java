package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDAnnotation_getBorder_Test {

    @Test
    public void testGetBorder_WhenBorderIsNull_ShouldReturnDefaultBorder() {
        // Arrange
        PDAnnotation annotation = Mockito.mock(PDAnnotation.class);
        COSArray defaultBorder = new COSArray();
        defaultBorder.add(COSInteger.ZERO);
        defaultBorder.add(COSInteger.ZERO);
        defaultBorder.add(COSInteger.ONE);

        // Mocking the behavior of getCOSObject to return a valid COSDictionary
        COSDictionary cosDictionary = Mockito.mock(COSDictionary.class);
        Mockito.when(annotation.getCOSObject()).thenReturn(cosDictionary);
        Mockito.when(cosDictionary.getCOSArray(COSName.BORDER)).thenReturn(null);

        // Act
        COSArray resultBorder = annotation.getBorder();

        // Assert
        assertEquals(defaultBorder, resultBorder, "Expected default border [0, 0, 1] when no border is set.");
    }

    @Test
    public void testGetBorder_WhenBorderHasLessThanThreeElements_ShouldReturnCorrectlyPaddedBorder() {
        // Arrange
        PDAnnotation annotation = Mockito.mock(PDAnnotation.class);
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.ZERO);
        originalBorder.add(COSInteger.ZERO); // Only two elements

        // Mocking the behavior of getCOSObject to return a valid COSDictionary
        COSDictionary cosDictionary = Mockito.mock(COSDictionary.class);
        Mockito.when(annotation.getCOSObject()).thenReturn(cosDictionary);
        Mockito.when(cosDictionary.getCOSArray(COSName.BORDER)).thenReturn(originalBorder);

        // Act
        COSArray resultBorder = annotation.getBorder();

        // Assert
        COSArray expectedBorder = new COSArray();
        expectedBorder.add(COSInteger.ZERO);
        expectedBorder.add(COSInteger.ZERO);
        expectedBorder.add(COSInteger.ZERO); // Padding
        expectedBorder.add(COSInteger.ZERO); // Padding
        expectedBorder.add(COSInteger.ONE); // Default width

        assertEquals(expectedBorder, resultBorder, "Expected border should be padded with zeros to have three elements.");
    }

    @Test
    public void testGetBorder_WhenBorderHasThreeElements_ShouldReturnOriginalBorder() {
        // Arrange
        PDAnnotation annotation = Mockito.mock(PDAnnotation.class);
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.ZERO);
        originalBorder.add(COSInteger.ZERO);
        originalBorder.add(COSInteger.ONE); // Valid border

        // Mocking the behavior of getCOSObject to return a valid COSDictionary
        COSDictionary cosDictionary = Mockito.mock(COSDictionary.class);
        Mockito.when(annotation.getCOSObject()).thenReturn(cosDictionary);
        Mockito.when(cosDictionary.getCOSArray(COSName.BORDER)).thenReturn(originalBorder);

        // Act
        COSArray resultBorder = annotation.getBorder();

        // Assert
        assertEquals(originalBorder, resultBorder, "Expected border should be the same as the original when it has three elements.");
    }
}