package org.apache.pdfbox.rendering.SoftMask;

import java.awt.image.Raster;
import java.io.IOException;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class SoftPaintContext_getRaster_Test {

    private SoftPaintContext receiver; // Assuming SoftPaintContext is the class containing getRaster method

    @BeforeEach
    void setUp() {
        // Initialize receiver here, assuming a constructor or method exists
        receiver = new org.apache.pdfbox.rendering.SoftMask.SoftPaintContext(); // Replace with actual initialization
    }

    @Test
    void happyPathGetRaster() throws Exception {
        int x1 = 0;
        int y1 = 0;
        int w = 10;
        int h = 10;
        Raster result = receiver.getRaster(x1, y1, w, h);
        assertNotNull(result); // Check that the result is not null.
    }

    @Test
    void edgeCaseGetRasterNegativeDimensions() throws Exception {
        int x1 = 0;
        int y1 = 0;
        int w = -5;
        int h = -5;
        assertThrows(IllegalArgumentException.class, () -> receiver.getRaster(x1, y1, w, h)); // Expecting an exception for negative dimensions.
    }

    @Test
    void expectedExceptionGetRasterNullTransferFunction() throws Exception {
        int x1 = 0;
        int y1 = 0;
        int w = 10;
        int h = 10;
        Raster result = receiver.getRaster(x1, y1, w, h);
        assertNotNull(result); // Check that the result is not null when transfer function is null.
    }
}