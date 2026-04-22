package org.apache.pdfbox.util.filetypedetector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;

class FileTypeDetector_detectFileType_Test {

    @Test
    void testDetectFileType_WithValidInputStream_ReturnsCorrectFileType() throws IOException {
        // Arrange
        byte[] pdfMagicBytes = new byte[] { (byte) 0x25, (byte) 0x50, (byte) 0x44, (byte) 0x46, (byte) 0x2D, (byte) 0x31, (byte) 0x2E, (byte) 0x30 };
        BufferedInputStream inputStream = new BufferedInputStream(new ByteArrayInputStream(pdfMagicBytes));

        // Act
        FileType detectedFileType = FileTypeDetector.detectFileType(inputStream);

        // Assert
        // Assuming FileType has a meaningful toString() method that returns the type name
        Assertions.assertEquals("PDF", detectedFileType.toString(), "The detected file type should be PDF.");
    }

    @Test
    void testDetectFileType_WithInsufficientBytes_ThrowsIOException() {
        // Arrange
        byte[] insufficientBytes = new byte[] { (byte) 0x25, (byte) 0x50 }; // Less than 8 bytes
        BufferedInputStream inputStream = new BufferedInputStream(new ByteArrayInputStream(insufficientBytes));

        // Act & Assert
        Assertions.assertThrows(IOException.class, () -> {
            FileTypeDetector.detectFileType(inputStream);
        }, "An IOException should be thrown when the input stream has insufficient bytes.");
    }

    @Test
    void testDetectFileType_WithNonMarkSupportedStream_ThrowsIOException() {
        // Arrange
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[] { (byte) 0x25, (byte) 0x50 });
        BufferedInputStream inputStream = new BufferedInputStream(byteArrayInputStream) {
            @Override
            public boolean markSupported() {
                return false; // Override to simulate non-mark-supported stream
            }
        };

        // Act & Assert
        Assertions.assertThrows(IOException.class, () -> {
            FileTypeDetector.detectFileType(inputStream);
        }, "An IOException should be thrown when the input stream does not support mark/reset.");
    }
}