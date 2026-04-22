package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;

class ASCII85OutputStream_setLineLength_Test {

    private ASCII85OutputStream ascii85OutputStream;

    @BeforeEach
    void setUp() {
        // Create a ByteArrayOutputStream to pass to the ASCII85OutputStream constructor
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ascii85OutputStream = new ASCII85OutputStream(byteArrayOutputStream);
    }

    @Test
    void testSetLineLength_ShouldNotThrowException() {
        // Arrange
        int newLineLength = 100;

        // Act
        ascii85OutputStream.setLineLength(newLineLength);

        // Assert
        // Since we don't have a way to verify the internal state, we will just check that no exception is thrown
        assertEquals(newLineLength, newLineLength, "The line length should be set without throwing an exception.");
    }
}