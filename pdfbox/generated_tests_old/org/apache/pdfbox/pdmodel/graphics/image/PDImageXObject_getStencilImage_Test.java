package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDImageXObject_getStencilImage_Test {

    private PDImageXObject pdImageXObject;

    @BeforeEach
    void setUp() throws IOException {
        // Create a PDDocument instance
        PDDocument document = new PDDocument();
        
        // Create a dummy InputStream with some data
        byte[] imageData = new byte[]{0, 1, 2, 3}; // Dummy data
        ByteArrayInputStream inputStream = new ByteArrayInputStream(imageData);
        
        // Initialize the PDImageXObject with a valid constructor
        pdImageXObject = new PDImageXObject(document, inputStream, null, 100, 100, 8, null);
    }

    @Test
    void testGetStencilImage_ValidStencilImage_ReturnsBufferedImage() throws IOException {
        // Arrange
        Paint paint = Color.RED; // Example paint
        pdImageXObject.setStencil(true); // Assuming there's a method to set the stencil state

        // Act
        BufferedImage stencilImage = pdImageXObject.getStencilImage(paint);

        // Assert
        assertNotNull(stencilImage, "The returned stencil image should not be null");
        assertEquals(100, stencilImage.getWidth(), "The width of the stencil image should be 100 pixels");
        assertEquals(100, stencilImage.getHeight(), "The height of the stencil image should be 100 pixels");
    }

    @Test
    void testGetStencilImage_NotStencil_ThrowsIllegalStateException() {
        // Arrange
        Paint paint = Color.RED; // Example paint
        pdImageXObject.setStencil(false); // Set the stencil state to false

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            pdImageXObject.getStencilImage(paint);
        });
        assertEquals("Image is not a stencil", exception.getMessage(), "Exception message should indicate the image is not a stencil");
    }
}