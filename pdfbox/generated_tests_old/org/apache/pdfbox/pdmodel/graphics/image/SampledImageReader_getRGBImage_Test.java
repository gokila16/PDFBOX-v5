package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSArray; // Importing COSArray
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace; // Importing PDColorSpace
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB; // Importing a concrete subclass of PDColorSpace
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SampledImageReader_getRGBImage_Test {

    @Test
    void testGetRGBImage_ValidInput_ReturnsBufferedImage() throws IOException {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        Rectangle region = new Rectangle(0, 0, 100, 100);
        int subsampling = 1;
        COSArray colorKey = new COSArray(); // Initialize COSArray

        // Mocking the behavior of the PDImage
        Mockito.when(mockImage.isEmpty()).thenReturn(false);
        Mockito.when(mockImage.getColorSpace()).thenReturn(new PDDeviceRGB()); // Use a concrete subclass
        Mockito.when(mockImage.getWidth()).thenReturn(100);
        Mockito.when(mockImage.getHeight()).thenReturn(100);
        Mockito.when(mockImage.getBitsPerComponent()).thenReturn(8);
        
        // Act
        BufferedImage resultImage = SampledImageReader.getRGBImage(mockImage, region, subsampling, colorKey);

        // Assert
        assertNotNull(resultImage, "The returned BufferedImage should not be null");
        assertEquals(100, resultImage.getWidth(), "The width of the resulting image should match the expected width");
        assertEquals(100, resultImage.getHeight(), "The height of the resulting image should match the expected height");
    }

    @Test
    void testGetRGBImage_EmptyImage_ThrowsIOException() {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        Rectangle region = new Rectangle(0, 0, 100, 100);
        int subsampling = 1;
        COSArray colorKey = new COSArray(); // Initialize COSArray

        // Mocking the behavior of the PDImage to simulate an empty image
        Mockito.when(mockImage.isEmpty()).thenReturn(true);

        // Act & Assert
        assertThrows(IOException.class, () -> {
            SampledImageReader.getRGBImage(mockImage, region, subsampling, colorKey);
        }, "Expected IOException for empty image");
    }

    @Test
    void testGetRGBImage_InvalidDimensions_ThrowsIOException() {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        Rectangle region = new Rectangle(0, 0, 0, 0); // Invalid region
        int subsampling = 1;
        COSArray colorKey = new COSArray(); // Initialize COSArray

        // Mocking the behavior of the PDImage
        Mockito.when(mockImage.isEmpty()).thenReturn(false);
        Mockito.when(mockImage.getColorSpace()).thenReturn(new PDDeviceRGB()); // Use a concrete subclass
        Mockito.when(mockImage.getWidth()).thenReturn(100);
        Mockito.when(mockImage.getHeight()).thenReturn(100);
        Mockito.when(mockImage.getBitsPerComponent()).thenReturn(8);

        // Act & Assert
        assertThrows(IOException.class, () -> {
            SampledImageReader.getRGBImage(mockImage, region, subsampling, colorKey);
        }, "Expected IOException for invalid dimensions");
    }

    @Test
    void testGetRGBImage_NegativeSubsampling_ThrowsIOException() {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        Rectangle region = new Rectangle(0, 0, 100, 100);
        int subsampling = -1; // Invalid subsampling
        COSArray colorKey = new COSArray(); // Initialize COSArray

        // Mocking the behavior of the PDImage
        Mockito.when(mockImage.isEmpty()).thenReturn(false);
        Mockito.when(mockImage.getColorSpace()).thenReturn(new PDDeviceRGB()); // Use a concrete subclass
        Mockito.when(mockImage.getWidth()).thenReturn(100);
        Mockito.when(mockImage.getHeight()).thenReturn(100);
        Mockito.when(mockImage.getBitsPerComponent()).thenReturn(8);

        // Act & Assert
        assertThrows(IOException.class, () -> {
            SampledImageReader.getRGBImage(mockImage, region, subsampling, colorKey);
        }, "Expected IOException for negative subsampling");
    }
}