package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDPolygonAppearanceHandler_generateNormalAppearance_Test {

    private PDPolygonAppearanceHandler polygonAppearanceHandler;
    private PDAnnotationPolygon mockAnnotation;
    private PDRectangle mockRectangle;
    private PDDocument mockDocument;

    @BeforeEach
    void setUp() {
        mockDocument = mock(PDDocument.class);
        mockAnnotation = mock(PDAnnotationPolygon.class);
        mockRectangle = mock(PDRectangle.class);
        
        // Set up the mock annotation to return the mock rectangle
        when(mockAnnotation.getRectangle()).thenReturn(mockRectangle);
        
        // Create the handler with the mock annotation and document
        polygonAppearanceHandler = new PDPolygonAppearanceHandler(mockAnnotation, mockDocument);
    }

    @Test
    void testGenerateNormalAppearance_ValidRectangle_UpdatesRectangle() throws IOException {
        // Arrange
        float lineWidth = 2.0f;
        when(polygonAppearanceHandler.getLineWidth()).thenReturn(lineWidth);
        
        // Mock the rectangle's initial values
        when(mockRectangle.getLowerLeftX()).thenReturn(5.0f);
        when(mockRectangle.getLowerLeftY()).thenReturn(5.0f);
        when(mockRectangle.getUpperRightX()).thenReturn(15.0f);
        when(mockRectangle.getUpperRightY()).thenReturn(15.0f);

        // Act
        polygonAppearanceHandler.generateNormalAppearance();

        // Assert
        verify(mockRectangle).setLowerLeftX(3.0f); // minX - lineWidth
        verify(mockRectangle).setLowerLeftY(3.0f); // minY - lineWidth
        verify(mockRectangle).setUpperRightX(17.0f); // maxX + lineWidth
        verify(mockRectangle).setUpperRightY(17.0f); // maxY + lineWidth
    }

    @Test
    void testGenerateNormalAppearance_NullRectangle_DoesNotProceed() throws IOException {
        // Arrange
        when(mockAnnotation.getRectangle()).thenReturn(null);
        
        // Act
        polygonAppearanceHandler.generateNormalAppearance();

        // Assert
        verify(mockRectangle, never()).setLowerLeftX(anyFloat());
        verify(mockRectangle, never()).setLowerLeftY(anyFloat());
        verify(mockRectangle, never()).setUpperRightX(anyFloat());
        verify(mockRectangle, never()).setUpperRightY(anyFloat());
    }
}