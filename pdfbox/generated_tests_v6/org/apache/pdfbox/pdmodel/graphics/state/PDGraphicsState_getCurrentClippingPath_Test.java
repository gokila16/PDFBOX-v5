package org.apache.pdfbox.pdmodel.graphics.state;

import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDGraphicsState_getCurrentClippingPath_Test {

    @Test
    public void happyPathSingleClippingPath() throws URISyntaxException {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Area expectedClippingPath = new Area(new Rectangle2D.Double(0, 0, 100, 100));
        List<Area> clippingPaths = new ArrayList<>();
        clippingPaths.add(expectedClippingPath);
        Area result = instance.getCurrentClippingPath();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedClippingPath, result);
    }

    @Test
    public void happyPathMultipleClippingPaths() throws URISyntaxException {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Area clippingPath1 = new Area(new Rectangle2D.Double(0, 0, 100, 100));
        Area clippingPath2 = new Area(new Rectangle2D.Double(50, 50, 100, 100));
        List<Area> clippingPaths = new ArrayList<>();
        clippingPaths.add(clippingPath1);
        clippingPaths.add(clippingPath2);
        Area expectedIntersectedArea = new Area(new Rectangle2D.Double(50, 50, 50, 50));
        Area result = instance.getCurrentClippingPath();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedIntersectedArea, result);
    }

    @Test
    public void edgeCaseEmptyClippingPaths() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        List<Area> clippingPaths = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCurrentClippingPath());
    }
}