package org.apache.pdfbox.pdmodel;

import java.awt.geom.AffineTransform;
import java.io.ByteArrayOutputStream; // Importing the correct class
import java.io.IOException;

import org.apache.pdfbox.util.Matrix; // Importing the Matrix class
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDAbstractContentStream_setTextMatrix_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock implementation of PDAbstractContentStream
        contentStream = new PDAbstractContentStream(new PDDocument(), new ByteArrayOutputStream(), new PDResources()) {
            @Override
            protected void write() throws IOException {
                // Mock implementation of the write method
            }
        };
    }

    @Test
    void testSetTextMatrix_ValidMatrix_CallsWriteMethods() throws IOException {
        // Arrange
        AffineTransform validAffineTransform = new AffineTransform(1, 0, 0, 1, 0, 0); // Identity matrix
        Matrix validMatrix = new Matrix(validAffineTransform.getScaleX(), validAffineTransform.getShearY(),
                                         validAffineTransform.getShearX(), validAffineTransform.getScaleY(),
                                         validAffineTransform.getTranslateX(), validAffineTransform.getTranslateY());
        contentStream.beginText(); // Start text mode

        // Act & Assert
        assertDoesNotThrow(() -> contentStream.setTextMatrix(validMatrix));
        // Additional assertions can be added here to verify the expected behavior
    }

    @Test
    void testSetTextMatrix_NotInTextMode_ThrowsIllegalStateException() {
        // Arrange
        AffineTransform validAffineTransform = new AffineTransform(1, 0, 0, 1, 0, 0); // Identity matrix
        Matrix validMatrix = new Matrix(validAffineTransform.getScaleX(), validAffineTransform.getShearY(),
                                         validAffineTransform.getShearX(), validAffineTransform.getScaleY(),
                                         validAffineTransform.getTranslateX(), validAffineTransform.getTranslateY());

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> contentStream.setTextMatrix(validMatrix),
                "Error: must call beginText() before setTextMatrix");
    }
}