package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLinkAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDLinkAppearanceHandler_generateNormalAppearance_Test {

    private PDLinkAppearanceHandler linkAppearanceHandler;
    private PDAnnotationLink mockAnnotation;

    @BeforeEach
    void setUp() {
        // Assuming PDLinkAppearanceHandler requires a PDAnnotationLink and PDDocument
        mockAnnotation = mock(PDAnnotationLink.class);
        linkAppearanceHandler = new PDLinkAppearanceHandler(mockAnnotation, null); // Pass null for PDDocument
    }

    @Test
    void testGenerateNormalAppearance_withValidRectangle() throws IOException {
        // Arrange
        PDRectangle rectangle = new PDRectangle(100, 100, 200, 50);
        when(mockAnnotation.getRectangle()).thenReturn(rectangle);
        when(mockAnnotation.getBorderStyle()).thenReturn(new PDBorderStyleDictionary());
        when(mockAnnotation.getQuadPoints()).thenReturn(null);

        // Act
        linkAppearanceHandler.generateNormalAppearance();

        // Assert
        // Here you would typically verify that the correct methods were called on the content stream
        // This part is omitted as it requires a mock for the content stream
    }

    @Test
    void testGenerateNormalAppearance_withNullRectangle() {
        // Arrange
        when(mockAnnotation.getRectangle()).thenReturn(null);

        // Act
        linkAppearanceHandler.generateNormalAppearance();

        // Assert
        // No exception should be thrown and nothing should happen
    }

    @Test
    void testGenerateNormalAppearance_withQuadPointsOutsideRectangle() throws IOException {
        // Arrange
        PDRectangle rectangle = new PDRectangle(100, 100, 200, 50);
        when(mockAnnotation.getRectangle()).thenReturn(rectangle);
        when(mockAnnotation.getQuadPoints()).thenReturn(new float[]{50, 50, 300, 50}); // Outside the rectangle

        // Act
        linkAppearanceHandler.generateNormalAppearance();

        // Assert
        // Additional verification logic would go here based on how the content stream is mocked
    }
}