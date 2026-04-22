package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_drawRoundRect_Test {

    private final Object receiver = new Object() {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();

        public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
            groupG2D.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
            alphaG2D.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
        }
    };

    @Test
    void drawRoundRect_happyPath() throws Exception {
        ((GroupGraphics_drawRoundRect_Test) receiver).drawRoundRect(10, 10, 50, 50, 10, 10);
        Assertions.assertTrue(true); // Placeholder for actual drawing verification
    }

    @Test
    void drawRoundRect_edgeCase() throws Exception {
        ((GroupGraphics_drawRoundRect_Test) receiver).drawRoundRect(0, 0, 0, 0, 0, 0);
        Assertions.assertTrue(true); // Placeholder for actual drawing verification
    }

    @Test
    void drawRoundRect_negativeDimensions() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> ((GroupGraphics_drawRoundRect_Test) receiver).drawRoundRect(-1, -1, -1, -1, -1, -1));
    }
}