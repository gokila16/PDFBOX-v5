package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AxialShadingContext_getRaster_Test {

    @Test
    void happyPathTest() throws Exception {
        PDShadingType2 shading = (PDShadingType2) null; // Create a valid shading object if needed
        AxialShadingContext instance = new AxialShadingContext(shading, (ColorModel) null, new AffineTransform(), (Matrix) null, new Rectangle(0, 0, 100, 100));
        Raster raster = instance.getRaster(0, 0, 10, 10);
        Assertions.assertNotNull(raster);
    }

    @Test
    void edgeCaseTestWithZeroWidthAndHeight() throws Exception {
        PDShadingType2 shading = (PDShadingType2) null; // Create a valid shading object if needed
        AxialShadingContext instance = new AxialShadingContext(shading, (ColorModel) null, new AffineTransform(), (Matrix) null, new Rectangle(0, 0, 100, 100));
        Raster raster = instance.getRaster(0, 0, 0, 0);
        Assertions.assertNotNull(raster);
    }

    @Test
    void exceptionTestWithNullBackground() throws Exception {
        PDShadingType2 shading = (PDShadingType2) null; // Create a valid shading object if needed
        AxialShadingContext instance = new AxialShadingContext(shading, (ColorModel) null, new AffineTransform(), (Matrix) null, new Rectangle(0, 0, 100, 100));
        Assertions.assertThrows(NullPointerException.class, () -> instance.getRaster(0, 0, 10, 10));
    }
}