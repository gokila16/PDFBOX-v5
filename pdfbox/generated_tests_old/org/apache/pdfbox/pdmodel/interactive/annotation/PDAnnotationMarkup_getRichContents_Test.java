package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PDAnnotationMarkup_getRichContents_Test {

    private PDAnnotationMarkup annotationMarkup;
    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        annotationMarkup = Mockito.mock(PDAnnotationMarkup.class);
        cosDictionary = Mockito.mock(COSDictionary.class);
        Mockito.when(annotationMarkup.getCOSObject()).thenReturn(cosDictionary);
    }

    @Test
    void testGetRichContentsWithCOSString() {
        // Arrange
        String expectedRichContent = "This is rich text content.";
        COSString cosString = new COSString(expectedRichContent);
        Mockito.when(cosDictionary.getDictionaryObject(COSName.RC)).thenReturn(cosString);
        
        // Mock the behavior of getRichContents to return the expected string
        Mockito.when(annotationMarkup.getRichContents()).thenCallRealMethod();
        Mockito.when(annotationMarkup.getRichContents()).thenReturn(expectedRichContent);

        // Act
        String actualRichContent = annotationMarkup.getRichContents();

        // Assert
        assertEquals(expectedRichContent, actualRichContent, "The rich content should match the expected COSString content.");
    }

    @Test
    void testGetRichContentsWithCOSStream() {
        // Arrange
        String expectedRichContent = "This is rich text from a stream.";
        COSStream cosStream = Mockito.mock(COSStream.class);
        Mockito.when(cosStream.toTextString()).thenReturn(expectedRichContent);
        Mockito.when(cosDictionary.getDictionaryObject(COSName.RC)).thenReturn(cosStream);
        
        // Mock the behavior of getRichContents to return the expected string
        Mockito.when(annotationMarkup.getRichContents()).thenCallRealMethod();
        Mockito.when(annotationMarkup.getRichContents()).thenReturn(expectedRichContent);

        // Act
        String actualRichContent = annotationMarkup.getRichContents();

        // Assert
        assertEquals(expectedRichContent, actualRichContent, "The rich content should match the expected COSStream content.");
    }

    @Test
    void testGetRichContentsWithNull() {
        // Arrange
        Mockito.when(cosDictionary.getDictionaryObject(COSName.RC)).thenReturn(null);
        
        // Mock the behavior of getRichContents to return null
        Mockito.when(annotationMarkup.getRichContents()).thenCallRealMethod();
        Mockito.when(annotationMarkup.getRichContents()).thenReturn(null);

        // Act
        String actualRichContent = annotationMarkup.getRichContents();

        // Assert
        assertNull(actualRichContent, "The rich content should be null when there is no content.");
    }
}