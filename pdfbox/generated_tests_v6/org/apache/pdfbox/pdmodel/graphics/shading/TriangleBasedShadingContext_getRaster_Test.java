package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import org.junit.jupiter.api.*;

class TriangleBasedShadingContext_getRaster_Test {

    private TriangleBasedShadingContext receiver;

    @BeforeEach
    void setUp() {
        receiver = new TriangleBasedShadingContextImpl(); // Use a concrete implementation
        // Set up necessary state for the receiver to ensure it is not empty and has a valid background
        receiver.setBackground(ColorModel.getRGBdefault()); // Use a valid ColorModel
        receiver.setData(new int[]{1, 2, 3, 4}); // Assuming a method to set data
    }

    @Test
    void happyPathTest() throws Exception {
        int x = 0;
        int y = 0;
        int w = 2;
        int h = 2;
        Raster raster = receiver.getRaster(x, y, w, h);
        Assertions.assertNotNull(raster);
        Assertions.assertEquals(w, raster.getWidth());
        Assertions.assertEquals(h, raster.getHeight());
    }

    @Test
    void edgeCaseTest() throws Exception {
        int x = 0;
        int y = 0;
        Raster raster = receiver.getRaster(x, y, 0, 0);
        Assertions.assertNotNull(raster);
        Assertions.assertEquals(0, raster.getWidth());
        Assertions.assertEquals(0, raster.getHeight());
    }

    @Test
    void nullBackgroundTest() throws Exception {
        receiver = new TriangleBasedShadingContextImpl(); // Use a concrete implementation
        receiver.setData(new int[]{}); // Assuming a method to set empty data
        receiver.setBackground((ColorModel) null); // Set background to null
        int x = 0;
        int y = 0;
        int w = 2;
        int h = 2;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.getRaster(x, y, w, h));
    }
}