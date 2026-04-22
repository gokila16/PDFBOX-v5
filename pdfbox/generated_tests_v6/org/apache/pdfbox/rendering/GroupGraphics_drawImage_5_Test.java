package org.apache.pdfbox.rendering;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class GroupGraphics_drawImage_5_Test {

    private final BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D graphics2D = (Graphics2D) bufferedImage.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(bufferedImage, graphics2D); // Corrected constructor call
    private final int dx1 = 0, dy1 = 0, dx2 = 100, dy2 = 100, sx1 = 0, sy1 = 0, sx2 = 100, sy2 = 100;

    @Test
    void happyPathDrawImage() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertTrue(receiver.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer));
    }

    @Test
    void edgeCaseDrawImage() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertTrue(receiver.drawImage(img, 0, 0, 0, 0, 0, 0, 0, 0, observer));
    }

    @Test
    void nullImageDrawImage() throws Exception {
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawImage(null, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer));
    }
}