package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import java.awt.color.ColorSpace;

class PDJPXColorSpace_getDefaultDecode_Test {

    @Test
    void testGetDefaultDecodeWithValidBitsPerComponent() {
        // Arrange
        ColorSpace cs = ColorSpace.getInstance(ColorSpace.CS_sRGB); // Using sRGB as a default ColorSpace
        PDJPXColorSpace colorSpace = new PDJPXColorSpace(cs);
        int bitsPerComponent = 8; // Example value for bits per component

        // Act
        float[] decodeValues = colorSpace.getDefaultDecode(bitsPerComponent);

        // Assert
        // Assuming the color space has 3 components (like RGB) and the min/max values are known
        float[] expectedDecodeValues = {0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f}; // Example expected values
        assertArrayEquals(expectedDecodeValues, decodeValues, "The decode values should match the expected min/max values for each component.");
    }

    @Test
    void testGetDefaultDecodeWithDifferentBitsPerComponent() {
        // Arrange
        ColorSpace cs = ColorSpace.getInstance(ColorSpace.CS_sRGB); // Using sRGB as a default ColorSpace
        PDJPXColorSpace colorSpace = new PDJPXColorSpace(cs);
        int bitsPerComponent = 16; // Another example value for bits per component

        // Act
        float[] decodeValues = colorSpace.getDefaultDecode(bitsPerComponent);

        // Assert
        // Adjusting expected values based on the assumption of normalized output
        float[] expectedDecodeValues = {0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f}; // Normalized values for 16 bits
        assertArrayEquals(expectedDecodeValues, decodeValues, "The decode values should match the expected min/max values for each component.");
    }
}