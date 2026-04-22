package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadialShadingContext_getRaster_Test {

    @Test
    public void happyPathTest() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((PDFunction) null, (PDFunction) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        Raster raster = instance.getRaster(0, 0, 10, 10);
        Assertions.assertNotNull(raster);
    }

    @Test
    public void edgeCaseTestWithZeroDimensions() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((PDFunction) null, (PDFunction) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        Raster raster = instance.getRaster(0, 0, 0, 0);
        Assertions.assertNotNull(raster);
    }

    @Test
    public void exceptionTestWithNullBackground() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((PDFunction) null, (PDFunction) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        Assertions.assertThrows(NullPointerException.class, () -> instance.getRaster(0, 0, 10, 10));
    }
}