package org.apache.pdfbox.pdmodel.graphics.blend.BlendComposite;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class BlendCompositeContext_compose_Test {

    private BlendCompositeContext blendCompositeContext;
    private BufferedImage srcImage;
    private BufferedImage dstInImage;
    private BufferedImage dstOutImage;

    @BeforeEach
    void setUp() {
        // Assuming BlendCompositeContext is a valid class in the package
        blendCompositeContext = new BlendCompositeContext();
        
        // Create a source image with a solid color (e.g., red)
        srcImage = new BufferedImage(5, 5, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = srcImage.createGraphics();
        g2d.setColor(new Color(255, 0, 0, 255)); // Red color
        g2d.fillRect(0, 0, 5, 5);
        g2d.dispose();

        // Create a destination image with a different solid color (e.g., blue)
        dstInImage = new BufferedImage(5, 5, BufferedImage.TYPE_INT_ARGB);
        g2d = dstInImage.createGraphics();
        g2d.setColor(new Color(0, 0, 255, 255)); // Blue color
        g2d.fillRect(0, 0, 5, 5);
        g2d.dispose();

        // Create an output image to hold the result
        dstOutImage = new BufferedImage(5, 5, BufferedImage.TYPE_INT_ARGB);
    }

    @Test
    void testCompose() {
        Raster srcRaster = srcImage.getRaster();
        Raster dstInRaster = dstInImage.getRaster();
        WritableRaster dstOutRaster = dstOutImage.getRaster();

        // Call the method under test
        blendCompositeContext.compose(srcRaster, dstInRaster, dstOutRaster);

        // Verify the output by checking the pixel values
        int[] expectedOutputPixel = {0, 0, 255, 255}; // Expected output after blending red and blue
        int[] actualOutputPixel = new int[4];
        dstOutRaster.getPixel(0, 0, actualOutputPixel);

        // Assert that the output pixel matches the expected output
        assertArrayEquals(expectedOutputPixel, actualOutputPixel, "The output pixel values do not match the expected values.");
    }
}