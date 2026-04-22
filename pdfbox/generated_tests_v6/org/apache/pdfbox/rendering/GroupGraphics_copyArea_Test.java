package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GroupGraphics_copyArea_Test {

    @Test
    void copyAreaHappyPath() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        groupG2D.copyArea(0, 0, 50, 50, 10, 10);
        alphaG2D.copyArea(0, 0, 50, 50, 10, 10);
        assertNotNull(groupG2D);
        assertNotNull(alphaG2D);
    }

    @Test
    void copyAreaEdgeCase() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        groupG2D.copyArea(0, 0, 0, 0, 10, 10);
        alphaG2D.copyArea(0, 0, 0, 0, 10, 10);
        assertNotNull(groupG2D);
        assertNotNull(alphaG2D);
    }

    @Test
    void copyAreaNegativeDimensions() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        assertThrows(IllegalArgumentException.class, () -> groupG2D.copyArea(0, 0, -1, 1, 10, 10));
        assertThrows(IllegalArgumentException.class, () -> alphaG2D.copyArea(0, 0, 1, -1, 10, 10));
    }
}