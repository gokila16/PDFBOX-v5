package org.apache.pdfbox.rendering;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class GroupGraphics_drawImage_3_Test {

    private final BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D graphics2D = (Graphics2D) bufferedImage.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(bufferedImage, graphics2D); // Corrected constructor call

    @Test
    void drawImageHappyPath() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        int x = 0;
        int y = 0;
        int width = 100;
        int height = 100;
        Assertions.assertTrue(receiver.drawImage(img, x, y, width, height, observer));
    }

    @Test
    void drawImageEdgeCaseNegativeDimensions() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        int x = 0;
        int y = 0;
        int width = -50;
        int height = -50;
        Assertions.assertFalse(receiver.drawImage(img, x, y, width, height, observer));
    }

    @Test
    void drawImageNullImage() throws Exception {
        Image img = null;
        ImageObserver observer = new ImageObserver() {
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        int x = 0;
        int y = 0;
        int width = 100;
        int height = 100;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawImage(img, x, y, width, height, observer));
    }
}