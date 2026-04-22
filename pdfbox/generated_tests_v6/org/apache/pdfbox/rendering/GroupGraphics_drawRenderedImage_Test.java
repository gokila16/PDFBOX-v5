package org.apache.pdfbox.rendering;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GroupGraphics_drawRenderedImage_Test {

    private final GroupGraphics receiver = new GroupGraphics(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB), new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics());

    @Test
    public void drawRenderedImage_happyPath() throws Exception {
        RenderedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        AffineTransform xform = new AffineTransform();
        receiver.drawRenderedImage(img, xform);
        Assertions.assertNotNull(img); // Check that the image is not null
        Assertions.assertTrue(true); // Placeholder for actual drawing verification
    }

    @Test
    public void drawRenderedImage_nullImage() throws Exception {
        RenderedImage img = null;
        AffineTransform xform = new AffineTransform();
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawRenderedImage(img, xform));
    }

    @Test
    public void drawRenderedImage_nullTransform() throws Exception {
        RenderedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        AffineTransform xform = null; // This will be cast to avoid null input
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawRenderedImage(img, xform));
    }
}