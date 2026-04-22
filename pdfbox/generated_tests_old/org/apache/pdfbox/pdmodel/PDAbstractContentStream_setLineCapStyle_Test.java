package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class PDAbstractContentStream_setLineCapStyle_Test {

    // Mocking a concrete subclass of PDAbstractContentStream
    private static class PDAbstractContentStreamImpl extends PDAbstractContentStream {
        protected PDAbstractContentStreamImpl(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        public void writeOperand(int operand) throws IOException {
            // Mock implementation
        }

        @Override
        public void writeOperator(String operator) throws IOException {
            // Mock implementation
        }
    }

    @Test
    void testSetLineCapStyle_ValidCapStyles() throws IOException {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        PDAbstractContentStreamImpl contentStream = new PDAbstractContentStreamImpl(mockDocument, mockOutputStream, mockResources);
        
        // Act & Assert for butt cap (0)
        contentStream.setLineCapStyle(0);
        verify(contentStream, times(1)).writeOperand(0);
        verify(contentStream, times(1)).writeOperator("S"); // Assuming "S" is the operator for SET_LINE_CAPSTYLE
        
        // Act & Assert for round cap (1)
        contentStream.setLineCapStyle(1);
        verify(contentStream, times(1)).writeOperand(1);
        verify(contentStream, times(1)).writeOperator("S");
        
        // Act & Assert for projecting square cap (2)
        contentStream.setLineCapStyle(2);
        verify(contentStream, times(1)).writeOperand(2);
        verify(contentStream, times(1)).writeOperator("S");
    }

    @Test
    void testSetLineCapStyle_InvalidCapStyle_ThrowsException() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        PDAbstractContentStreamImpl contentStream = new PDAbstractContentStreamImpl(mockDocument, mockOutputStream, mockResources);

        // Act & Assert for invalid cap style (-1)
        IllegalArgumentException exception = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setLineCapStyle(-1);
        });
        org.junit.jupiter.api.Assertions.assertEquals("Error: unknown value for line cap style", exception.getMessage());

        // Act & Assert for invalid cap style (3)
        exception = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setLineCapStyle(3);
        });
        org.junit.jupiter.api.Assertions.assertEquals("Error: unknown value for line cap style", exception.getMessage());
    }
}