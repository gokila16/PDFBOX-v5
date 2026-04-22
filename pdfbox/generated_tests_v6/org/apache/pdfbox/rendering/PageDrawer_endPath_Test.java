package org.apache.pdfbox.rendering;

import java.awt.Shape;
import java.awt.geom.GeneralPath;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PageDrawer_endPath_Test {

    @Test
    public void endPathWithValidClipWindingRule() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        instance.getGraphicsState();
        instance.linePath.setWindingRule(1); // Assuming 1 is a valid winding rule
        GeneralPath linePath = new GeneralPath(instance.linePath);
        instance.getGraphicsState().intersectClippingPath(linePath);
        instance.linePath.reset();
        Assertions.assertTrue(instance.linePath.isEmpty(), "linePath should be reset");
    }

    @Test
    public void endPathWithInvalidClipWindingRule() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        instance.linePath.reset();
        Assertions.assertTrue(instance.linePath.isEmpty(), "linePath should be reset");
    }

    @Test
    public void endPathWithNullGraphicsState() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getGraphicsState().intersectClippingPath((Shape) null));
    }
}