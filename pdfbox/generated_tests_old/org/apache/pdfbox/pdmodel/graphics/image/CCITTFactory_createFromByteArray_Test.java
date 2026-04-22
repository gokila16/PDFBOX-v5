package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CCITTFactory_createFromByteArray_Test {

    @Test
    public void testCreateFromByteArray_ValidInput_ReturnsPDImageXObject() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] validTiffByteArray = createValidTiffByteArray(); // Create a valid TIFF byte array
        int imageNumber = 0;

        // Act
        PDImageXObject imageXObject = CCITTFactory.createFromByteArray(document, validTiffByteArray, imageNumber);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for valid input.");
        
        // Clean up
        document.close();
    }

    @Test
    public void testCreateFromByteArray_InvalidTiff_ThrowsIOException() {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] invalidTiffByteArray = new byte[]{0, 1, 2, 3}; // Example of an invalid TIFF byte array
        int imageNumber = 0;

        // Act & Assert
        assertThrows(IOException.class, () -> {
            CCITTFactory.createFromByteArray(document, invalidTiffByteArray, imageNumber);
        }, "Expected an IOException to be thrown for invalid TIFF data.");

        // Clean up
        try {
            document.close();
        } catch (IOException e) {
            // Handle the exception if needed
        }
    }

    // Helper method to create a valid TIFF byte array for testing
    private byte[] createValidTiffByteArray() {
        // A minimal valid TIFF header for a CCITT T4 image
        return new byte[]{
            0x49, 0x20, 0x49, // "II" - Little-endian
            0x2A, 0x00, 0x00, 0x00, 0x08, // TIFF header
            0x00, 0x01, 0x00, 0x01, // First IFD
            0x00, 0x02, 0x00, 0x00, // ImageWidth
            0x00, 0x03, 0x00, 0x00, // ImageLength
            0x00, 0x04, 0x00, 0x00, // BitsPerSample
            0x00, 0x05, 0x00, 0x00, // Compression
            0x00, 0x06, 0x00, 0x00, // PhotometricInterpretation
            0x00, 0x07, 0x00, 0x00, // StripOffsets
            0x00, 0x08, 0x00, 0x00, // SamplesPerPixel
            0x00, 0x09, 0x00, 0x00, // RowsPerStrip
            0x00, 0x0A, 0x00, 0x00, // StripByteCounts
            0x00, 0x0B, 0x00, 0x00, // XResolution
            0x00, 0x0C, 0x00, 0x00, // YResolution
            0x00, 0x0D, 0x00, 0x00, // ResolutionUnit
            0x00, 0x0E, 0x00, 0x00, // PageNumber
            0x00, 0x0F, 0x00, 0x00, // Software
            0x00, 0x10, 0x00, 0x00, // DateTime
            0x00, 0x00, 0x00, 0x00  // End of IFD
        };
    }
}