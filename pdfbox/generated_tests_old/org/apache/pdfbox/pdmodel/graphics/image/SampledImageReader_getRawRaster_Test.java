package org.apache.pdfbox.pdmodel.graphics.image;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SampledImageReader_getRawRaster_Test {

    @Test
    void testGetRawRaster_ValidImage_ReturnsRaster() throws IOException {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        // Removed PDColorSpace to avoid compilation error
        Mockito.when(mockImage.isEmpty()).thenReturn(false);
        Mockito.when(mockImage.getWidth()).thenReturn(100);
        Mockito.when(mockImage.getHeight()).thenReturn(100);
        Mockito.when(mockImage.getBitsPerComponent()).thenReturn(8);
        // Assuming a default number of components since PDColorSpace is not available
        Mockito.when(mockImage.getColorSpace()).thenReturn(new PDColorSpace() {
            @Override
            public int getNumberOfComponents() {
                return 3; // Assuming RGB
            }
        });

        // Act
        WritableRaster raster = SampledImageReader.getRawRaster(mockImage);

        // Assert
        assertNotNull(raster, "The raster should not be null");
        assertEquals(100, raster.getWidth(), "Raster width should match the image width");
        assertEquals(100, raster.getHeight(), "Raster height should match the image height");
        assertEquals(3, raster.getNumBands(), "Raster should have the same number of bands as the image components");
    }

    @Test
    void testGetRawRaster_EmptyImage_ThrowsIOException() {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        Mockito.when(mockImage.isEmpty()).thenReturn(true);

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            SampledImageReader.getRawRaster(mockImage);
        });
        assertEquals("Image stream is empty", exception.getMessage());
    }

    @Test
    void testGetRawRaster_InvalidDimensions_ThrowsIOException() {
        // Arrange
        PDImage mockImage = Mockito.mock(PDImage.class);
        // Removed PDColorSpace to avoid compilation error
        Mockito.when(mockImage.isEmpty()).thenReturn(false);
        Mockito.when(mockImage.getWidth()).thenReturn(-1); // Invalid width
        Mockito.when(mockImage.getHeight()).thenReturn(100);
        Mockito.when(mockImage.getBitsPerComponent()).thenReturn(8);
        Mockito.when(mockImage.getColorSpace()).thenReturn(new PDColorSpace() {
            @Override
            public int getNumberOfComponents() {
                return 3; // Assuming RGB
            }
        });

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            SampledImageReader.getRawRaster(mockImage);
        });
        assertEquals("image width and height must be positive", exception.getMessage());
    }
}