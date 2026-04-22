package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class PDAbstractContentStream_setStrokingColor_2_Test {

    // Create a concrete subclass for testing purposes
    private static class TestContentStream extends PDAbstractContentStream {
        private float[] lastColor = new float[4];

        public TestContentStream(PDDocument document, ByteArrayOutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        public void setStrokingColor(float c, float m, float y, float k) throws IOException {
            // Call the actual method (assuming it exists in the parent class)
            super.setStrokingColor(c, m, y, k);
            lastColor[0] = c;
            lastColor[1] = m;
            lastColor[2] = y;
            lastColor[3] = k;
        }

        public float[] getLastStrokingColor() {
            return lastColor;
        }
    }

    private final TestContentStream contentStream;

    public PDAbstractContentStream_setStrokingColor_2_Test() {
        // Create dummy instances for the constructor
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDResources resources = new PDResources();
        contentStream = new TestContentStream(document, outputStream, resources);
    }

    @Test
    void testSetStrokingColor_ValidParameters_ShouldSetColor() throws IOException {
        // Arrange
        float cyan = 0.5f;
        float magenta = 0.3f;
        float yellow = 0.2f;
        float black = 0.1f;

        // Act
        contentStream.setStrokingColor(cyan, magenta, yellow, black);

        // Assert
        float[] lastColor = contentStream.getLastStrokingColor();
        assertArrayEquals(new float[]{cyan, magenta, yellow, black}, lastColor, "The stroking color should match the set values.");
    }

    @Test
    void testSetStrokingColor_InvalidParameters_ShouldThrowIllegalArgumentException() {
        // Arrange
        float invalidCyan = 1.2f; // Invalid value
        float validMagenta = 0.5f;
        float validYellow = 0.5f;
        float validBlack = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setStrokingColor(invalidCyan, validMagenta, validYellow, validBlack);
        });

        assertEquals("Parameters must be within 0..1, but are (1.20,0.50,0.50,0.50)", exception.getMessage());
    }

    @Test
    void testSetStrokingColor_ValuesAtBounds_ShouldSetColor() throws IOException {
        // Arrange
        float cyan = 0.0f;
        float magenta = 1.0f;
        float yellow = 0.0f;
        float black = 1.0f;

        // Act
        contentStream.setStrokingColor(cyan, magenta, yellow, black);

        // Assert
        float[] lastColor = contentStream.getLastStrokingColor();
        assertArrayEquals(new float[]{cyan, magenta, yellow, black}, lastColor, "The stroking color should match the set values at bounds.");
    }
}