package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.ImageObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class GroupGraphics_drawImage_0_Test {

    private final BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D graphics2D = (Graphics2D) bufferedImage.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(bufferedImage, graphics2D); // Corrected constructor call
    private final Color bgcolor = Color.WHITE; // Assuming a default background color
    private final int x = 0; // Default x coordinate
    private final int y = 0; // Default y coordinate

    @Test
    void drawImage_happyPath() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertTrue(receiver.drawImage(img, x, y, bgcolor, observer));
    }

    @Test
    void drawImage_edgeCase() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertFalse(receiver.drawImage(img, -10, -10, bgcolor, observer));
    }

    @Test
    void drawImage_nullImage() throws Exception {
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawImage(null, x, y, bgcolor, observer));
    }
}