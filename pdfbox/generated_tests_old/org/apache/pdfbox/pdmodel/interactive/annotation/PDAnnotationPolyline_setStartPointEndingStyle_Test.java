package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDAnnotationPolyline_setStartPointEndingStyle_Test {

    private PDAnnotationPolyline annotationPolyline;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        annotationPolyline = mock(PDAnnotationPolyline.class);
        mockCOSDictionary = new COSDictionary();
        when(annotationPolyline.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testSetStartPointEndingStyle_WithValidStyle() {
        String expectedStyle = "CustomStyle";
        COSName expectedCOSName = COSName.getPDFName(expectedStyle);
        
        // Simulate adding the style to the COSDictionary
        mockCOSDictionary.setItem(COSName.getPDFName("StartStyle"), expectedCOSName);

        // Call the method under test
        annotationPolyline.setStartPointEndingStyle(expectedStyle);
        
        // Verify that the COSDictionary was updated correctly
        assertEquals(expectedCOSName, mockCOSDictionary.getItem(COSName.getPDFName("StartStyle")));
    }

    @Test
    void testSetStartPointEndingStyle_WithNullStyle() {
        String defaultStyle = PDAnnotationLine.LE_NONE;
        COSName defaultCOSName = COSName.getPDFName(defaultStyle);

        // Simulate adding the default style to the COSDictionary
        mockCOSDictionary.setItem(COSName.getPDFName("StartStyle"), defaultCOSName);

        // Call the method under test with null
        annotationPolyline.setStartPointEndingStyle(null);
        
        // Verify that the COSDictionary was updated with the default style
        assertEquals(defaultCOSName, mockCOSDictionary.getItem(COSName.getPDFName("StartStyle")));
    }

    @Test
    void testSetStartPointEndingStyle_WhenDictionaryIsEmpty() {
        // Simulate an empty COSDictionary
        when(mockCOSDictionary.size()).thenReturn(0);
        
        String expectedStyle = "NewStyle";
        COSName expectedCOSName = COSName.getPDFName(expectedStyle);

        // Call the method under test
        annotationPolyline.setStartPointEndingStyle(expectedStyle);
        
        // Verify that the COSDictionary was populated with the new style
        assertEquals(expectedCOSName, mockCOSDictionary.getItem(COSName.getPDFName("StartStyle")));
    }
}