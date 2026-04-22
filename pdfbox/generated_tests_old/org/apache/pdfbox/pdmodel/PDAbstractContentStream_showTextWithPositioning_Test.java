package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

// Create a concrete subclass for testing purposes
class TestPDAbstractContentStream extends PDAbstractContentStream {
    // Implement the abstract methods as needed for the test
    protected TestPDAbstractContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
        super(document, outputStream, resources);
    }

    @Override
    protected void write(String string) throws IOException {
        // Mock implementation
    }

    @Override
    protected void writeOperator(String operator) throws IOException {
        // Mock implementation
    }

    @Override
    protected void showTextInternal(String text) throws IOException {
        // Mock implementation
    }

    @Override
    protected void writeOperand(float operand) throws IOException {
        // Mock implementation
    }
}

class PDAbstractContentStream_showTextWithPositioning_Test {

    @Test
    void testShowTextWithPositioning() throws IOException {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        
        TestPDAbstractContentStream contentStream = Mockito.spy(new TestPDAbstractContentStream(mockDocument, mockOutputStream, mockResources));
        Object[] textWithPositioningArray = new Object[]{
                "Hello", 100f, "World", -50f
        };

        // Act
        contentStream.showTextWithPositioning(textWithPositioningArray);

        // Assert
        verify(contentStream, times(1)).write("[");
        verify(contentStream, times(1)).write("] ");
        verify(contentStream, times(1)).writeOperator("Tj"); // Assuming "Tj" is the operator for showing text
        verify(contentStream, times(1)).showTextInternal("Hello");
        verify(contentStream, times(1)).writeOperand(100f);
        verify(contentStream, times(1)).showTextInternal("World");
        verify(contentStream, times(1)).writeOperand(-50f);
    }

    @Test
    void testShowTextWithPositioningThrowsExceptionForInvalidInput() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        PDResources mockResources = Mockito.mock(PDResources.class);
        
        TestPDAbstractContentStream contentStream = new TestPDAbstractContentStream(mockDocument, mockOutputStream, mockResources);
        Object[] invalidInput = new Object[]{
                "Hello", 100f, 42, "World" // 42 is an invalid type
        };

        // Act & Assert
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            contentStream.showTextWithPositioning(invalidInput);
        });

        // Verify the exception message
        String expectedMessage = "Argument must consist of array of Float and String types";
        String actualMessage = exception.getMessage();
        org.junit.jupiter.api.Assertions.assertTrue(actualMessage.contains(expectedMessage));
    }
}