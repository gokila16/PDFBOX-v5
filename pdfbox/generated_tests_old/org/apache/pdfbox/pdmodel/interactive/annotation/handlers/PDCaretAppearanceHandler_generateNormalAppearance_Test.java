package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class PDCaretAppearanceHandler_generateNormalAppearance_Test {

    private PDCaretAppearanceHandler caretAppearanceHandler;
    private PDAnnotationCaret mockAnnotation;
    private PDAppearanceStream mockAppearanceStream;

    @BeforeEach
    void setUp() {
        mockAnnotation = mock(PDAnnotationCaret.class);
        mockAppearanceStream = mock(PDAppearanceStream.class);
        caretAppearanceHandler = new PDCaretAppearanceHandler(mockAnnotation);
        
        when(mockAnnotation.getNormalAppearanceStream()).thenReturn(mockAppearanceStream);
        when(mockAnnotation.getConstantOpacity()).thenReturn(1.0f);
        when(mockAnnotation.getRectangle()).thenReturn(new PDRectangle(100, 50));
    }

    @Test
    void testGenerateNormalAppearance_createsExpectedAppearance() throws IOException {
        // Act
        caretAppearanceHandler.generateNormalAppearance();

        // Assert
        verify(mockAppearanceStream).setBBox(any(PDRectangle.class));
        assertNotNull(mockAppearanceStream);
        
        // Check if the rectangle was set correctly
        PDRectangle expectedBBox = new PDRectangle(100, 50);
        verify(mockAppearanceStream).setBBox(expectedBBox);
        
        // Verify that the rectangle differences were set
        verify(mockAnnotation).setRectDifferences(anyFloat());
        verify(mockAnnotation).setRectangle(any(PDRectangle.class));
    }
}