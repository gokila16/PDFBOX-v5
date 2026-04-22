package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDSeparation_toRGBImage_Test {

    @Test
    public void testToRGBImage_withValidRaster_returnsRGBImage() throws IOException {
        // Arrange
        WritableRaster mockRaster = Mockito.mock(WritableRaster.class);
        PDColorSpace mockColorSpace = Mockito.mock(PDColorSpace.class);
        PDSeparation separation = new PDSeparation(mockColorSpace);

        // Mock the behavior of the raster
        Mockito.when(mockRaster.getWidth()).thenReturn(2);
        Mockito.when(mockRaster.getHeight()).thenReturn(2);
        
        // Mock the alternate color space to return a valid RGB image
        BufferedImage mockRGBImage = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB);
        Mockito.when(mockColorSpace.toRGBImage(Mockito.any())).thenReturn(mockRGBImage);

        // Act
        BufferedImage resultImage = separation.toRGBImage(mockRaster);

        // Assert
        assertNotNull(resultImage, "The resulting image should not be null");
    }

    @Test
    public void testToRGBImage_withLabColorSpace_returnsRGBImage() throws IOException {
        // Arrange
        WritableRaster mockRaster = Mockito.mock(WritableRaster.class);
        PDColorSpace labColorSpace = Mockito.mock(PDColorSpace.class); // Mocking PDColorSpace for Lab
        PDSeparation separation = new PDSeparation(labColorSpace);

        // Mock the behavior of the raster
        Mockito.when(mockRaster.getWidth()).thenReturn(2);
        Mockito.when(mockRaster.getHeight()).thenReturn(2);
        
        // Mock the alternate color space to return a valid RGB image
        BufferedImage mockRGBImage = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB);
        Mockito.when(labColorSpace.toRGBImage(Mockito.any())).thenReturn(mockRGBImage);

        // Act
        BufferedImage resultImage = separation.toRGBImage(mockRaster);

        // Assert
        assertNotNull(resultImage, "The resulting image should not be null");
    }
}