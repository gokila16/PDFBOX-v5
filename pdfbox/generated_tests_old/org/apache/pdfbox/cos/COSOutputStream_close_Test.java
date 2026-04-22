package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class COSOutputStream_close_Test {

    private COSOutputStream cosOutputStream;
    private OutputStream mockOutputStream;

    @BeforeEach
    void setUp() {
        mockOutputStream = mock(OutputStream.class);
        
        // Create a dummy COSDictionary and RandomAccessStreamCache
        COSDictionary dummyDictionary = new COSDictionary();
        RandomAccessStreamCache dummyCache = new RandomAccessStreamCache();

        // Initialize the COSOutputStream with the mock OutputStream and dummy parameters
        cosOutputStream = new COSOutputStream(Collections.emptyList(), dummyDictionary, mockOutputStream, dummyCache);
    }

    @Test
    void testClose_ShouldCloseOutputStream() throws IOException {
        // Act
        cosOutputStream.close();

        // Assert
        verify(mockOutputStream, times(1)).close(); // Ensure the output stream is closed
    }

    @Test
    void testClose_ShouldThrowIOException_WhenOutputStreamThrowsIOException() throws IOException {
        // Arrange
        doThrow(new IOException("Output stream error")).when(mockOutputStream).close();

        // Act & Assert
        assertThrows(IOException.class, () -> cosOutputStream.close());
    }
}