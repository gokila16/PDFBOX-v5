package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class JPEGFactory_createFromByteArray_Test {

    @Test
    void testCreateFromByteArray_ValidJPEG_ReturnsPDImageXObject() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] jpegData = createSampleJPEGData(); // This method creates a valid JPEG byte array

        // Act
        PDImageXObject pdImage = JPEGFactory.createFromByteArray(document, jpegData);

        // Assert
        assertNotNull(pdImage, "The PDImageXObject should not be null.");

        // Clean up
        document.close();
    }

    private byte[] createSampleJPEGData() {
        // A minimal valid JPEG byte array (1x1 pixel, white)
        return new byte[] {
            (byte) 0xFF, (byte) 0xD8, // JPEG SOI
            (byte) 0xFF, (byte) 0xE0, // APP0 marker
            0x00, 0x10, // Length of APP0
            'J', 'F', 'I', 'F', 0x00, // "JFIF" identifier
            0x01, 0x01, // Version
            0x00, // Units
            0x00, 0x01, 0x00, 0x01, // X and Y density
            0x00, 0x00, // Thumbnail width and height
            (byte) 0xFF, (byte) 0xC0, // Start of Frame (SOF0)
            0x00, 0x11, // Length
            0x00, // Precision
            0x00, 0x01, // Height
            0x00, 0x01, // Width
            0x01, // Number of components
            0x01, // Component ID
            0x00, // Sampling factors
            0x00, // Quantization table
            (byte) 0xFF, (byte) 0xDA, // Start of Scan
            0x00, 0x0C, // Length
            0x01, // Number of components
            0x01, // Component ID
            0x00, // DC and AC Huffman table
            0x00, // End of Scan
            (byte) 0xFF, (byte) 0xD9  // JPEG EOI
        };
    }
}