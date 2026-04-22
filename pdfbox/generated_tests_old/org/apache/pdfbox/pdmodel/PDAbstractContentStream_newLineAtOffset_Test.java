package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

class PDAbstractContentStream_newLineAtOffset_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        PDDocument mockDocument = mock(PDDocument.class);
        OutputStream mockOutputStream = mock(OutputStream.class);
        PDResources resources = new PDResources(); // Create a real instance of PDResources
        
        contentStream = new PDAbstractContentStream(mockDocument, mockOutputStream, resources) {
            @Override
            protected void writeOperand(float operand) {
                // Mock implementation for testing
            }

            @Override
            protected void writeOperator(String operator) {
                // Mock implementation for testing
            }
        };
    }

    @Test
    void testNewLineAtOffset_throwsExceptionWhenNotInTextMode() {
        // Arrange
        float translationX = 10.0f;
        float translationY = 20.0f;

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            contentStream.newLineAtOffset(translationX, translationY);
        });
    }

    @Test
    void testNewLineAtOffset_writesOperandsAndOperatorWhenInTextMode() throws IOException {
        // Arrange
        contentStream.beginText(); // Assuming this method sets inTextMode to true
        float translationX = 15.0f;
        float translationY = 25.0f;

        // Act
        contentStream.newLineAtOffset(translationX, translationY);

        // Assert
        verify(contentStream).writeOperand(translationX);
        verify(contentStream).writeOperand(translationY);
        verify(contentStream).writeOperator("Tm"); // Assuming "Tm" is the operator for MOVE_TEXT
    }
}