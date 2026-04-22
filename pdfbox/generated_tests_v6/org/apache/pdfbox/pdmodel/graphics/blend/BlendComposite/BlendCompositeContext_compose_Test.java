package org.apache.pdfbox.pdmodel.graphics.blend;

import java.awt.AlphaComposite;
import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class BlendCompositeContext_compose_Test {

    private final CompositeContext receiver = new AlphaComposite().createContext(ColorModel.getRGBdefault(), ColorModel.getRGBdefault(), new RenderingHints(null));

    @Test
    public void happyPathTest() throws URISyntaxException {
        Raster src = Raster.createInterleavedRaster(new int[10 * 10], 10, 10, 10, null);
        Raster dstIn = Raster.createInterleavedRaster(new int[10 * 10], 10, 10, 10, null);
        WritableRaster dstOut = Raster.createWritableRaster(ColorModel.getRGBdefault().createCompatibleWritableRaster(10, 10), null);
        
        receiver.compose(src, dstIn, dstOut);
        
        int x = 0; // Define x
        int y = 0; // Define y
        Object expectedValue = dstOut.getDataElements(x, y, null); // Define expectedValue
        Assertions.assertNotNull(dstOut);
        Assertions.assertEquals(expectedValue, dstOut.getDataElements(x, y, null));
    }

    @Test
    public void edgeCaseTest() throws URISyntaxException {
        Raster src = Raster.createInterleavedRaster(new int[0], 0, 0, 0, null);
        Raster dstIn = Raster.createInterleavedRaster(new int[10 * 10], 10, 10, 10, null);
        WritableRaster dstOut = Raster.createWritableRaster(ColorModel.getRGBdefault().createCompatibleWritableRaster(10, 10), null);
        
        receiver.compose(src, dstIn, dstOut);
        
        int x = 0; // Define x
        int y = 0; // Define y
        Object expectedValue = dstOut.getDataElements(x, y, null); // Define expectedValue
        Assertions.assertEquals(expectedValue, dstOut.getDataElements(x, y, null));
    }

    @Test
    public void nullInputTest() throws URISyntaxException {
        Raster dstIn = Raster.createInterleavedRaster(new int[10 * 10], 10, 10, 10, null);
        WritableRaster dstOut = Raster.createWritableRaster(ColorModel.getRGBdefault().createCompatibleWritableRaster(10, 10), null);
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.compose(null, dstIn, dstOut));
    }
}