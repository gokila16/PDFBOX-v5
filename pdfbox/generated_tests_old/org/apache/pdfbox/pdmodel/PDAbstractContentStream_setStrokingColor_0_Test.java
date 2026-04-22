package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDAbstractContentStream_setStrokingColor_0_Test {

    private PDAbstractContentStream contentStream;
    private PDColor mockColor;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
        mockColor = mock(PDColor.class);
    }

    @Test
    void testSetStrokingColorWithValidColor() throws IOException {
        // Arrange
        when(mockColor.getColorSpace()).thenReturn(null); // Mocking a color space
        when(mockColor.getComponents()).thenReturn(new float[]{0.5f, 0.5f, 0.5f});
        
        // Act
        contentStream.setStrokingColor(mockColor);
        
        // Assert
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperator("SC"); // Assuming "SC" is the operator for setting stroking color
    }

    @Test
    void testSetStrokingColorWithDifferentColorSpace() throws IOException {
        // Arrange
        PDColor anotherColor = mock(PDColor.class);
        when(anotherColor.getColorSpace()).thenReturn(null); // Mocking a different color space
        when(anotherColor.getComponents()).thenReturn(new float[]{0.1f, 0.2f});

        // Act
        contentStream.setStrokingColor(anotherColor);
        
        // Assert
        verify(contentStream).writeOperand(0.1f);
        verify(contentStream).writeOperand(0.2f);
        verify(contentStream).writeOperator("SC"); // Assuming "SC" is the operator for setting stroking color
    }
}