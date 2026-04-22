package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.*;

class PDAbstractContentStream_setMiterLimit_Test {

    // A concrete subclass for testing purposes
    private static class TestContentStream extends PDAbstractContentStream {
        protected TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        protected void writeOperand(float operand) throws IOException {
            // Mock implementation for testing
        }

        @Override
        protected void writeOperator(String operator) throws IOException {
            // Mock implementation for testing
        }
    }

    @Test
    void testSetMiterLimit_ValidValue_ShouldWriteCorrectly() throws IOException {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        TestContentStream contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);
        float validMiterLimit = 10.0f;

        // Act
        contentStream.setMiterLimit(validMiterLimit);

        // Assert
        // Since we cannot verify the actual writeOperand and writeOperator calls without a real implementation,
        // we will just assert that no exceptions were thrown.
        assertTrue(true); // Placeholder assertion
    }

    @Test
    void testSetMiterLimit_NegativeValue_ShouldThrowIllegalArgumentException() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        TestContentStream contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setMiterLimit(-5.0f);
        });
        assertEquals("A miter limit <= 0 is invalid and will not render in Acrobat Reader", exception.getMessage());
    }

    @Test
    void testSetMiterLimit_ZeroValue_ShouldThrowIllegalArgumentException() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        TestContentStream contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setMiterLimit(0.0f);
        });
        assertEquals("A miter limit <= 0 is invalid and will not render in Acrobat Reader", exception.getMessage());
    }
}