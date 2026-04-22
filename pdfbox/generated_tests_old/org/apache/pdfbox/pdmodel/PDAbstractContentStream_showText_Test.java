package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PDAbstractContentStream_showText_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class); // Use static import for mock
    }

    @Test
    void testShowText_withValidText_shouldCallShowTextInternalAndWriteOperator() throws IOException {
        // Arrange
        String inputText = "Hello, PDF!";
        doNothing().when(contentStream).showTextInternal(inputText);
        doNothing().when(contentStream).write(anyString());
        doNothing().when(contentStream).writeOperator(anyString());

        // Act
        contentStream.showText(inputText);

        // Assert
        verify(contentStream, times(1)).showTextInternal(inputText);
        verify(contentStream, times(1)).write(" ");
        verify(contentStream, times(1)).writeOperator("Tj"); // Use "Tj" as the operator name
    }

    @Test
    void testShowText_withNullText_shouldThrowIllegalArgumentException() {
        // Arrange
        String inputText = null;

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.showText(inputText);
        });

        String expectedMessage = "Text cannot be null";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    // Additional tests can be added here for other scenarios
}