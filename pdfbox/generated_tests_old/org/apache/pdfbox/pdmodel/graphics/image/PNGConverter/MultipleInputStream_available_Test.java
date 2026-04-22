package org.apache.pdfbox.pdmodel.graphics.image.PNGConverter;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Ensure to use the fully qualified name for PNGConverter
class MultipleInputStream_available_Test {

    @Test
    void testAvailableWhenStreamIsEnsured() throws IOException {
        // Arrange
        org.apache.pdfbox.pdmodel.graphics.image.PNGConverter pngConverter = new org.apache.pdfbox.pdmodel.graphics.image.PNGConverter(); // Use fully qualified name
        pngConverter.ensureStream(); // Ensure the stream is set up
        
        // Act
        int result = pngConverter.available();
        
        // Assert
        assertEquals(1, result, "The available method should return 1 when the stream is ensured.");
    }

    @Test
    void testAvailableWhenStreamIsNotEnsured() throws IOException {
        // Arrange
        org.apache.pdfbox.pdmodel.graphics.image.PNGConverter pngConverter = new org.apache.pdfbox.pdmodel.graphics.image.PNGConverter(); // Use fully qualified name
        // Do not ensure the stream
        
        // Act
        int result = pngConverter.available();
        
        // Assert
        assertEquals(0, result, "The available method should return 0 when the stream is not ensured.");
    }
}