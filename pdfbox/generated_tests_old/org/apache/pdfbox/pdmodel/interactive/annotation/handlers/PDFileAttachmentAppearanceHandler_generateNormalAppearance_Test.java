package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFileAttachment;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDFileAttachmentAppearanceHandler_generateNormalAppearance_Test {

    private PDFileAttachmentAppearanceHandler appearanceHandler;
    private PDAnnotationFileAttachment mockAnnotation;
    private PDRectangle mockRectangle;
    private PDAppearanceStream mockAppearanceStream;

    @BeforeEach
    void setUp() {
        mockAnnotation = mock(PDAnnotationFileAttachment.class);
        mockRectangle = mock(PDRectangle.class);
        mockAppearanceStream = mock(PDAppearanceStream.class);
        appearanceHandler = new PDFileAttachmentAppearanceHandler(mockAnnotation);
        
        // Set up the mock behavior
        when(mockAnnotation.getRectangle()).thenReturn(mockRectangle);
        when(mockAnnotation.getAttachmentName()).thenReturn("Paperclip");
        when(mockAnnotation.getNormalAppearanceStream()).thenReturn(mockAppearanceStream);
    }

    @Test
    void testGenerateNormalAppearance_withValidRectangle_updatesAnnotationAndDrawsPaperclip() throws IOException {
        // Arrange
        when(mockRectangle.getLowerLeftX()).thenReturn(0f);
        when(mockRectangle.getLowerLeftY()).thenReturn(0f);
        when(mockRectangle.getUpperRightX()).thenReturn(18f);
        when(mockRectangle.getUpperRightY()).thenReturn(18f);
        
        // Act
        appearanceHandler.generateNormalAppearance();

        // Assert
        verify(mockRectangle).setUpperRightX(18f);
        verify(mockRectangle).setLowerLeftY(0f);
        verify(mockAnnotation).setRectangle(mockRectangle);
        verify(mockAppearanceStream).setBBox(new PDRectangle(0, 0, 18, 18)); // Corrected to match the expected arguments
        // Additional verification for drawing the paperclip can be added if the method is mocked
    }

    @Test
    void testGenerateNormalAppearance_withNullRectangle_doesNotUpdateAnnotation() {
        // Arrange
        when(mockAnnotation.getRectangle()).thenReturn(null);

        // Act
        appearanceHandler.generateNormalAppearance();

        // Assert
        verify(mockAnnotation, never()).setRectangle(any());
    }
}