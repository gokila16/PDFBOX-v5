package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.ImageObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;

class GroupGraphics_drawImage_4_Test {

    private final int dx1 = 10, dy1 = 10, dx2 = 90, dy2 = 90;
    private final int sx1 = 0, sy1 = 0, sx2 = 100, sy2 = 100;
    private final Color bgcolor = Color.WHITE;
    private final GroupGraphics receiver = new GroupGraphics(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB), null); // Corrected constructor call

    @Test
    void happyPathDrawImage() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertTrue(receiver.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer));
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
        Assertions.assertTrue(receiver.drawImage(img, 0, 0, 0, 0, 0, 0, 0, 0, bgcolor, observer));
    }

    @Test
    void nullImageDrawImage() throws Exception {
        ImageObserver observer = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return true;
            }
        };
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawImage(null, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer));
    }
}