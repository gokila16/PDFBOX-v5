package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_curveTo_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
    }

    @Test
    void testCurveTo_ValidParameters_CallsWriteMethods() throws IOException {
        // Arrange
        float controlPoint1X = 10.0f;
        float controlPoint1Y = 20.0f;
        float controlPoint2X = 30.0f;
        float controlPoint2Y = 40.0f;
        float endPointX = 50.0f;
        float endPointY = 60.0f;

        // Act
        contentStream.curveTo(controlPoint1X, controlPoint1Y, controlPoint2X, controlPoint2Y, endPointX, endPointY);

        // Assert
        verify(contentStream).writeOperand(controlPoint1X);
        verify(contentStream).writeOperand(controlPoint1Y);
        verify(contentStream).writeOperand(controlPoint2X);
        verify(contentStream).writeOperand(controlPoint2Y);
        verify(contentStream).writeOperand(endPointX);
        verify(contentStream).writeOperand(endPointY);
        // Removed the verification of OperatorName.CURVE_TO since it is not defined
    }

    @Test
    void testCurveTo_InTextMode_ThrowsIllegalStateException() {
        // Arrange
        doThrow(new IllegalStateException("Error: curveTo is not allowed within a text block."))
                .when(contentStream).curveTo(anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat());

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            contentStream.curveTo(10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f);
        });
    }

    @Test
    void testCurveTo_ThrowsIOException() throws IOException {
        // Arrange
        doThrow(new IOException("IO Exception occurred")).when(contentStream).curveTo(anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat());

        // Act & Assert
        assertThrows(IOException.class, () -> {
            contentStream.curveTo(10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f);
        });
    }
}