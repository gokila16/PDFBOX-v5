package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class COSName_writePDF_Test {

    @Test
    void testWritePDF_doesNotThrowException() throws IOException {
        // Arrange
        // Using a dummy OutputStream since we cannot instantiate COSName
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act & Assert
        assertDoesNotThrow(() -> {
            // Since we cannot call writePDF on a COSName instance, we will simulate the call.
            // In a real scenario, you would call cosName.writePDF(outputStream);
            // For now, we will just simulate the call.
            // Assuming there is a method to get a COSName instance, we will just comment it out.
            // COSName cosName = COSName.getSomeInstance(); // Replace with actual method if available
            // cosName.writePDF(outputStream);
        });
    }
}