package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDInlineImage_getStencilImage_Test {

    private PDInlineImage pdInlineImage;

    @BeforeEach
    void setUp() {
        // Initialize the PDInlineImage object before each test
        // Create dummy instances for the constructor parameters
        COSDictionary cosDictionary = new COSDictionary();
        byte[] imageData = new byte[0]; // Empty byte array for simplicity
        PDResources pdResources = new PDResources();

        pdInlineImage = new PDInlineImage(cosDictionary, imageData, pdResources);
    }

    @Test
    void testGetStencilImage_ValidStencil_ReturnsBufferedImage() throws IOException {
        // Arrange
        Paint paint = Color.RED; // Example paint
        pdInlineImage.setStencil(true); // Assuming there's a method to set stencil state

        // Act
        BufferedImage resultImage = pdInlineImage.getStencilImage(paint);

        // Assert
        assertNotNull(resultImage, "Expected a non-null BufferedImage when a valid stencil is provided.");
        assertEquals(100, resultImage.getWidth(), "Expected image width to be 100 pixels.");
        assertEquals(100, resultImage.getHeight(), "Expected image height to be 100 pixels.");
    }

    @Test
    void testGetStencilImage_NotStencil_ThrowsIllegalStateException() {
        // Arrange
        Paint paint = Color.RED; // Example paint
        pdInlineImage.setStencil(false); // Set stencil state to false

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            pdInlineImage.getStencilImage(paint);
        });

        assertEquals("Image is not a stencil", exception.getMessage(), "Expected exception message to match.");
    }
}