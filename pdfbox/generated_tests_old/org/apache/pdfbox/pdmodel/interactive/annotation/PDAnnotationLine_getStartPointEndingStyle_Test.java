package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PDAnnotationLine_getStartPointEndingStyle_Test {

    private PDAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = mock(PDAnnotationLine.class);
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayIsNull_ReturnsLE_NONE() {
        when(annotationLine.getCOSObject()).thenReturn(mockCOSObject(null));

        String result = annotationLine.getStartPointEndingStyle();

        assertEquals(PDAnnotationLine.LE_NONE, result, "Expected LE_NONE when the COSArray is null.");
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayHasLessThanTwoElements_ReturnsLE_NONE() {
        COSArray arrayWithOneElement = new COSArray();
        arrayWithOneElement.add(COSName.getPDFName("LE_SOME_STYLE")); // Only one element

        when(annotationLine.getCOSObject()).thenReturn(mockCOSObject(arrayWithOneElement));

        String result = annotationLine.getStartPointEndingStyle();

        assertEquals(PDAnnotationLine.LE_NONE, result, "Expected LE_NONE when the COSArray has less than two elements.");
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayHasTwoElements_ReturnsFirstElementName() {
        COSArray arrayWithTwoElements = new COSArray();
        arrayWithTwoElements.add(COSName.getPDFName("LE_START_STYLE"));
        arrayWithTwoElements.add(COSName.getPDFName("LE_END_STYLE"));

        when(annotationLine.getCOSObject()).thenReturn(mockCOSObject(arrayWithTwoElements));

        String result = annotationLine.getStartPointEndingStyle();

        assertEquals("LE_START_STYLE", result, "Expected the first element name from the COSArray.");
    }

    private COSDictionary mockCOSObject(COSArray array) {
        // Create a mock for the COSDictionary
        COSDictionary cosObject = mock(COSDictionary.class);
        when(cosObject.getCOSArray(COSName.LE)).thenReturn(array);
        return cosObject;
    }
}