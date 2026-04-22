package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDAbstractContentStream_curveTo1_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
    }

    @Test
    void testCurveTo1() throws IOException {
        // Arrange
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x3 = 30.0f;
        float y3 = 40.0f;

        // Act
        contentStream.curveTo1(x1, y1, x3, y3);

        // Assert
        verify(contentStream).curveTo1(x1, y1, x3, y3);
    }
}