package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class COSStream_toTextString_Test {

    @Test
    void testToTextStringReturnsCorrectString() throws IOException {
        // Arrange
        String expectedString = "Hello, PDF!";
        byte[] byteArray = expectedString.getBytes();
        
        // Create a mock InputStream that returns the expected byte array
        InputStream mockInputStream = new ByteArrayInputStream(byteArray);
        
        // Create a mock COSInputStream that returns the mocked InputStream
        COSInputStream mockCOSInputStream = Mockito.mock(COSInputStream.class);
        when(mockCOSInputStream.getStream()).thenReturn(mockInputStream);
        
        // Mocking the createInputStream method to return the mocked COSInputStream
        COSStream cosStream = Mockito.spy(new COSStream());
        when(cosStream.createInputStream()).thenReturn(mockCOSInputStream);
        
        // Act
        String actualString = cosStream.toTextString();
        
        // Assert
        assertEquals(expectedString, actualString, "The text string returned should match the expected string.");
    }

    @Test
    void testToTextStringHandlesIOException() throws IOException {
        // Arrange
        COSStream cosStream = Mockito.spy(new COSStream());
        when(cosStream.createInputStream()).thenThrow(new IOException("Input stream error"));
        
        // Act
        String actualString = cosStream.toTextString();
        
        // Assert
        assertEquals("", actualString, "The text string should be empty when an IOException occurs.");
    }
}