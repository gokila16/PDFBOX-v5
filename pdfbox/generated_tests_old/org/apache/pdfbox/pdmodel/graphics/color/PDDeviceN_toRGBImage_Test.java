package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDDeviceN_toRGBImage_Test {

    private PDDeviceN pdDeviceN;

    @BeforeEach
    public void setUp() {
        pdDeviceN = new PDDeviceN();
    }

    @Test
    public void testToRGBImageWithAttributes() throws IOException {
        // Create a mock WritableRaster
        WritableRaster mockRaster = createMockRaster(100, 100);

        // Set attributes to simulate the condition
        pdDeviceN.setAttributes(new PDDeviceNAttributes()); // Assuming this is a valid call

        // Call the method under test
        BufferedImage resultImage = pdDeviceN.toRGBImage(mockRaster);

        // Verify the result
        assertNotNull(resultImage, "The resulting image should not be null.");
        assertEquals(100, resultImage.getWidth(), "The width of the resulting image should be 100.");
        assertEquals(100, resultImage.getHeight(), "The height of the resulting image should be 100.");
    }

    @Test
    public void testToRGBImageWithoutAttributes() throws IOException {
        // Create a mock WritableRaster
        WritableRaster mockRaster = createMockRaster(50, 50);

        // Ensure attributes are null to simulate the condition
        pdDeviceN.setAttributes(null); // Set attributes to null

        // Call the method under test
        BufferedImage resultImage = pdDeviceN.toRGBImage(mockRaster);

        // Verify the result
        assertNotNull(resultImage, "The resulting image should not be null.");
        assertEquals(50, resultImage.getWidth(), "The width of the resulting image should be 50.");
        assertEquals(50, resultImage.getHeight(), "The height of the resulting image should be 50.");
    }

    private WritableRaster createMockRaster(int width, int height) {
        // Create a mock WritableRaster for testing
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        return bufferedImage.getRaster();
    }
}