package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_clipRect_Test {

    @Test
    void clipRectHappyPath() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        groupG2D.clipRect(0, 0, 50, 50);
        alphaG2D.clipRect(0, 0, 50, 50);
        Assertions.assertNotNull(groupG2D.getClip()); // Check that the clip is set
    }

    @Test
    void clipRectEdgeCase() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        groupG2D.clipRect(10, 10, 0, 0);
        alphaG2D.clipRect(10, 10, 0, 0);
        Assertions.assertNotNull(groupG2D.getClip()); // Check that the clip is set even with zero dimensions
    }

    @Test
    void clipRectNegativeDimensions() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Assertions.assertThrows(IllegalArgumentException.class, () -> groupG2D.clipRect(10, 10, -5, 1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> alphaG2D.clipRect(10, 10, 1, -5));
    }
}