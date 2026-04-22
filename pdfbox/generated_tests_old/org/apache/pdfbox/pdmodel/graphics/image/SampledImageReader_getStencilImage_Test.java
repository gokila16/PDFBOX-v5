package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.graphics.image.PDImage; // Ensure this import is present
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace; // Import PDColorSpace
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SampledImageReader_getStencilImage_Test {

    @Test
    void testGetStencilImage_withValidInputs_returnsCorrectMaskedImage() throws IOException {
        // Arrange
        int imageWidth = 8;
        int imageHeight = 8;
        PDImage mockPDImage = Mockito.mock(PDImage.class);
        Mockito.when(mockPDImage.getWidth()).thenReturn(imageWidth);
        Mockito.when(mockPDImage.getHeight()).thenReturn(imageHeight);
        
        // Create a stencil mask (1s and 0s) for the test
        byte[] stencilData = new byte[] { (byte) 0b10101010 }; // Example stencil
        Mockito.when(mockPDImage.createInputStream()).thenReturn(new ByteArrayInputStream(stencilData));
        
        // Mock the color space to avoid NullPointerException
        PDColorSpace mockColorSpace = Mockito.mock(PDColorSpace.class);
        Mockito.when(mockColorSpace.getDefaultDecode(Mockito.anyInt())).thenReturn(new float[] { 0, 255 });
        Mockito.when(mockPDImage.getColorSpace()).thenReturn(mockColorSpace);
        
        // Paint to fill the visible portions
        Paint fillPaint = Color.RED;

        // Act
        BufferedImage resultImage = SampledImageReader.getStencilImage(mockPDImage, fillPaint);

        // Assert
        assertNotNull(resultImage, "The resulting image should not be null");
        assertEquals(imageWidth, resultImage.getWidth(), "The width of the resulting image should match the input width");
        assertEquals(imageHeight, resultImage.getHeight(), "The height of the resulting image should match the input height");

        // Check specific pixels to ensure they are filled correctly
        // Pixels corresponding to 1s in the stencil should be red (ARGB: 0xFFFF0000)
        assertEquals(Color.RED.getRGB(), resultImage.getRGB(0, 0), "Pixel (0,0) should be filled with red");
        assertEquals(Color.RED.getRGB(), resultImage.getRGB(2, 0), "Pixel (2,0) should be filled with red");
        assertEquals(Color.RED.getRGB(), resultImage.getRGB(4, 0), "Pixel (4,0) should be filled with red");
        assertEquals(Color.RED.getRGB(), resultImage.getRGB(6, 0), "Pixel (6,0) should be filled with red");

        // Pixels corresponding to 0s in the stencil should be transparent (ARGB: 0x00FFFFFF)
        assertEquals(0x00FFFFFF, resultImage.getRGB(1, 0), "Pixel (1,0) should be transparent");
        assertEquals(0x00FFFFFF, resultImage.getRGB(3, 0), "Pixel (3,0) should be transparent");
        assertEquals(0x00FFFFFF, resultImage.getRGB(5, 0), "Pixel (5,0) should be transparent");
        assertEquals(0x00FFFFFF, resultImage.getRGB(7, 0), "Pixel (7,0) should be transparent");
    }
}