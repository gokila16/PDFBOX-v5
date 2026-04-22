package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSName; // Correct import for COSName
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class PDAnnotation_getNormalAppearanceStream_Test {

    private PDAnnotation annotation;
    private PDAppearanceDictionary appearanceDictionary;
    private PDAppearanceEntry normalAppearanceEntry;

    @BeforeEach
    void setUp() {
        annotation = mock(PDAnnotation.class);
        appearanceDictionary = mock(PDAppearanceDictionary.class);
        normalAppearanceEntry = mock(PDAppearanceEntry.class);
    }

    @Test
    void testGetNormalAppearanceStream_WithNullAppearanceDictionary() {
        when(annotation.getAppearance()).thenReturn(null);

        PDAppearanceStream result = annotation.getNormalAppearanceStream();

        assertNull(result, "Expected null when appearance dictionary is null");
    }

    @Test
    void testGetNormalAppearanceStream_WithNullNormalAppearance() {
        when(annotation.getAppearance()).thenReturn(appearanceDictionary);
        when(appearanceDictionary.getNormalAppearance()).thenReturn(null);

        PDAppearanceStream result = annotation.getNormalAppearanceStream();

        assertNull(result, "Expected null when normal appearance is null");
    }

    @Test
    void testGetNormalAppearanceStream_WithNormalAppearanceAsStream() {
        when(annotation.getAppearance()).thenReturn(appearanceDictionary);
        when(appearanceDictionary.getNormalAppearance()).thenReturn(normalAppearanceEntry);
        when(normalAppearanceEntry.isSubDictionary()).thenReturn(false);
        
        // Create a mock PDAppearanceStream with a valid constructor
        PDAppearanceStream appearanceStream = mock(PDAppearanceStream.class);
        when(normalAppearanceEntry.getAppearanceStream()).thenReturn(appearanceStream);

        PDAppearanceStream result = annotation.getNormalAppearanceStream();

        assertNotNull(result, "Expected non-null appearance stream when normal appearance is a stream");
    }

    @Test
    void testGetNormalAppearanceStream_WithNormalAppearanceAsSubDictionary() {
        when(annotation.getAppearance()).thenReturn(appearanceDictionary);
        when(appearanceDictionary.getNormalAppearance()).thenReturn(normalAppearanceEntry);
        when(normalAppearanceEntry.isSubDictionary()).thenReturn(true);
        
        COSName stateName = COSName.getPDFName("Normal");
        when(annotation.getAppearanceState()).thenReturn(stateName);
        
        PDAppearanceDictionary subDictionary = mock(PDAppearanceDictionary.class);
        when(normalAppearanceEntry.getSubDictionary()).thenReturn(subDictionary);
        when(subDictionary.get(stateName)).thenReturn(mock(PDAppearanceStream.class));

        PDAppearanceStream result = annotation.getNormalAppearanceStream();

        assertNotNull(result, "Expected non-null appearance stream when normal appearance is a sub-dictionary");
    }
}