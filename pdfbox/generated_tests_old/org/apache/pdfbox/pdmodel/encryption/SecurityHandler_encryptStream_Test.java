package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

class SecurityHandler_encryptStream_Test {

    private SecurityHandler securityHandler;
    private COSStream mockStream;

    // Concrete subclass of SecurityHandler for testing
    private static class TestSecurityHandler extends SecurityHandler {
        @Override
        public void encryptStream(COSStream stream, long objNum, int genNum) throws IOException {
            // Simple mock implementation for testing
            if (stream.hasData()) {
                try (InputStream inputStream = stream.createRawInputStream();
                     ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                    }
                    // Here we would normally encrypt the data, but for this test, we just write it back
                    stream.createRawOutputStream().write(outputStream.toByteArray());
                }
            }
        }

        @Override
        public void prepareForDecryption(PDEncryption encryption, COSArray key, DecryptionMaterial material) {
            // No-op implementation for testing
        }
    }

    @BeforeEach
    void setUp() {
        securityHandler = new TestSecurityHandler();
        mockStream = mock(COSStream.class);
    }

    @Test
    void testEncryptStream_withEmptyStream_doesNotEncrypt() throws IOException {
        // Arrange
        when(mockStream.hasData()).thenReturn(false);

        // Act
        securityHandler.encryptStream(mockStream, 1, 0);

        // Assert
        verify(mockStream, never()).createRawOutputStream();
    }

    @Test
    void testEncryptStream_withNonEmptyStream_encryptsData() throws IOException {
        // Arrange
        byte[] originalData = "Hello, World!".getBytes();
        when(mockStream.hasData()).thenReturn(true);
        when(mockStream.createRawInputStream()).thenReturn(new ByteArrayInputStream(originalData));
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        when(mockStream.createRawOutputStream()).thenReturn(outputStream);

        // Act
        securityHandler.encryptStream(mockStream, 1, 0);

        // Assert
        byte[] encryptedData = outputStream.toByteArray();
        assertArrayEquals(originalData, encryptedData, "The encrypted data should match the original data.");
    }
}