package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_newLine_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
    }

    @Test
    void testNewLineThrowsExceptionWhenNotInTextMode() {
        // Act & Assert: Verify that an IllegalStateException is thrown
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.newLine();
        });

        // Assert: Check the exception message
        assertEquals("Must call beginText() before newLine()", exception.getMessage());
    }

    @Test
    void testNewLineWritesNextLineOperatorWhenInTextMode() throws IOException {
        // Arrange: Simulate being in text mode
        doNothing().when(contentStream).beginText(); // Simulate calling beginText
        contentStream.beginText(); // Call beginText to set the state to text mode

        // Act: Call the newLine method
        contentStream.newLine();

        // Assert: Verify that the writeOperator method was called with the expected operator
        verify(contentStream).writeOperator("NEXT_LINE"); // Adjust this as per your actual implementation
    }
}