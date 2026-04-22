package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.ImageObserver;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_drawImage_2_Test {

    private final GroupGraphics receiver = new GroupGraphics(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics()); // Corrected constructor call
    private final int x = 0;
    private final int y = 0;
    private final int width = 100;
    private final int height = 100;
    private final Color bgcolor = Color.WHITE;

    @Test
    void drawImage_happyPath() throws Exception {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertTrue(receiver.drawImage(img, x, y, width, height, bgcolor, observer));
    }

    @Test
    void drawImage_edgeCaseNegativeWidth() throws Exception {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.drawImage(img, x, y, -width, height, bgcolor, observer));
    }

    @Test
    void drawImage_nullImage() throws Exception {
        Image img = null;
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawImage(img, x, y, width, height, bgcolor, observer));
    }
}