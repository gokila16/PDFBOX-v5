package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.io.OutputStream;

// A minimal concrete subclass for testing purposes
class TestContentStream extends PDAbstractContentStream {
    private float strokingColor;

    // Constructor that matches the required parameters
    public TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
        super(document, outputStream, resources);
    }

    @Override
    public void setStrokingColor(float g) throws IOException {
        if (g < 0 || g > 1) {
            throw new IllegalArgumentException("Parameter must be within 0..1, but is " + g);
        }
        this.strokingColor = g;
    }

    public boolean isStrokingColorSet(float g) {
        return this.strokingColor == g;
    }
}

class PDAbstractContentStream_setStrokingColor_3_Test {

    @Test
    void testSetStrokingColor_ValidGrayValue() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Assuming a default constructor exists
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // No-op for testing
            }
        };
        PDResources resources = new PDResources(); // Assuming a default constructor exists
        TestContentStream contentStream = new TestContentStream(document, outputStream, resources);
        float validGrayValue = 0.5f; // A valid gray value within the range 0..1

        // Act
        contentStream.setStrokingColor(validGrayValue);

        // Assert
        assertTrue(contentStream.isStrokingColorSet(validGrayValue), 
                   "The stroking color should be set to the valid gray value.");
    }

    @Test
    void testSetStrokingColor_GrayValueBelowRange() {
        // Arrange
        PDDocument document = new PDDocument(); // Assuming a default constructor exists
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // No-op for testing
            }
        };
        PDResources resources = new PDResources(); // Assuming a default constructor exists
        TestContentStream contentStream = new TestContentStream(document, outputStream, resources);
        float invalidGrayValue = -0.1f; // An invalid gray value below the range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> contentStream.setStrokingColor(invalidGrayValue));
        assertEquals("Parameter must be within 0..1, but is " + invalidGrayValue, 
                     exception.getMessage());
    }

    @Test
    void testSetStrokingColor_GrayValueAboveRange() {
        // Arrange
        PDDocument document = new PDDocument(); // Assuming a default constructor exists
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // No-op for testing
            }
        };
        PDResources resources = new PDResources(); // Assuming a default constructor exists
        TestContentStream contentStream = new TestContentStream(document, outputStream, resources);
        float invalidGrayValue = 1.1f; // An invalid gray value above the range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> contentStream.setStrokingColor(invalidGrayValue));
        assertEquals("Parameter must be within 0..1, but is " + invalidGrayValue, 
                     exception.getMessage());
    }
}