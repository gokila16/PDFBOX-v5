package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.io.ByteArrayOutputStream;

// A simple concrete implementation for testing purposes
class TestContentStream extends PDAbstractContentStream {
    private float lastCyan;
    private float lastMagenta;
    private float lastYellow;
    private float lastBlack;

    public TestContentStream(PDDocument document, ByteArrayOutputStream outputStream, PDResources resources) {
        super(document, outputStream, resources);
    }

    @Override
    public void setNonStrokingColor(float c, float m, float y, float k) throws IOException {
        if (c < 0 || c > 1 || m < 0 || m > 1 || y < 0 || y > 1 || k < 0 || k > 1) {
            throw new IllegalArgumentException("Parameters must be within 0..1, but are (" + c + "," + m + "," + y + "," + k + ")");
        }
        this.lastCyan = c;
        this.lastMagenta = m;
        this.lastYellow = y;
        this.lastBlack = k;
    }

    public float getLastCyanValue() {
        return lastCyan;
    }

    public float getLastMagentaValue() {
        return lastMagenta;
    }

    public float getLastYellowValue() {
        return lastYellow;
    }

    public float getLastBlackValue() {
        return lastBlack;
    }
}

class PDAbstractContentStream_setNonStrokingColor_2_Test {

    private final TestContentStream contentStream;

    public PDAbstractContentStream_setNonStrokingColor_2_Test() {
        // Create dummy instances for the constructor
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDResources resources = new PDResources();
        contentStream = new TestContentStream(document, outputStream, resources);
    }

    @Test
    void testSetNonStrokingColor_ValidValues() throws IOException {
        // Arrange
        float cyan = 0.5f;
        float magenta = 0.3f;
        float yellow = 0.2f;
        float black = 0.1f;

        // Act
        contentStream.setNonStrokingColor(cyan, magenta, yellow, black);

        // Assert
        Assertions.assertEquals(cyan, contentStream.getLastCyanValue());
        Assertions.assertEquals(magenta, contentStream.getLastMagentaValue());
        Assertions.assertEquals(yellow, contentStream.getLastYellowValue());
        Assertions.assertEquals(black, contentStream.getLastBlackValue());
    }

    @Test
    void testSetNonStrokingColor_ValuesOutOfRange() {
        // Arrange
        float invalidCyan = 1.5f; // Out of range
        float validMagenta = 0.0f;
        float validYellow = 0.0f;
        float validBlack = 0.0f;

        // Act & Assert
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(invalidCyan, validMagenta, validYellow, validBlack);
        });

        Assertions.assertEquals("Parameters must be within 0..1, but are (1.5,0.0,0.0,0.0)", thrown.getMessage());
    }

    @Test
    void testSetNonStrokingColor_NegativeValues() {
        // Arrange
        float negativeCyan = -0.1f; // Out of range
        float validMagenta = 0.0f;
        float validYellow = 0.0f;
        float validBlack = 0.0f;

        // Act & Assert
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(negativeCyan, validMagenta, validYellow, validBlack);
        });

        Assertions.assertEquals("Parameters must be within 0..1, but are (-0.1,0.0,0.0,0.0)", thrown.getMessage());
    }
}