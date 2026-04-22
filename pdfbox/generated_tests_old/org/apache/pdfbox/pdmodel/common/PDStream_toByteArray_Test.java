package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDStream_toByteArray_Test {

    // Mocking the PDStream class to test the toByteArray method
    private static class PDStream {
        public byte[] toByteArray() throws IOException {
            try (InputStream is = createInputStream()) {
                return readInputStreamToByteArray(is);
            }
        }

        // Mocked method to simulate InputStream creation
        protected InputStream createInputStream() {
            // This will be overridden in the test
            return null;
        }

        // Helper method to read InputStream into a byte array
        private byte[] readInputStreamToByteArray(InputStream is) throws IOException {
            if (is == null) {
                return new byte[0];
            }
            byte[] buffer = new byte[1024]; // Buffer to hold bytes
            int bytesRead;
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            while ((bytesRead = is.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            return outputStream.toByteArray();
        }
    }

    @Test
    void testToByteArrayReturnsCorrectByteArray() throws IOException {
        // Arrange
        PDStream pdStream = Mockito.spy(new PDStream());
        byte[] expectedBytes = {1, 2, 3, 4, 5};
        InputStream mockInputStream = new ByteArrayInputStream(expectedBytes);
        
        // Mock the createInputStream method to return our mock InputStream
        Mockito.doReturn(mockInputStream).when(pdStream).createInputStream();

        // Act
        byte[] actualBytes = pdStream.toByteArray();

        // Assert
        assertArrayEquals(expectedBytes, actualBytes, "The byte arrays should be equal.");
    }

    @Test
    void testToByteArrayThrowsIOException() {
        // Arrange
        PDStream pdStream = Mockito.spy(new PDStream());
        
        // Mock the createInputStream method to throw an IOException
        Mockito.doThrow(new IOException("Simulated I/O error")).when(pdStream).createInputStream();

        // Act & Assert
        assertThrows(IOException.class, pdStream::toByteArray, "Expected to throw IOException.");
    }
}