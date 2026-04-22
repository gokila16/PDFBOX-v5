package org.apache.pdfbox.rendering;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class GroupGraphics_drawImage_1_Test {

    private final GroupGraphics receiver = new GroupGraphics(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB), (Graphics2D) null); // Corrected constructor call

    @Test
    void happyPathDrawImage() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        int x = 0;
        int y = 0;
        ImageObserver observer = null;
        boolean result = receiver.drawImage(img, x, y, observer);
        assertTrue(result);
    }

    @Test
    void edgeCaseNegativeCoordinates() throws Exception {
        Image img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        int x = -10;
        int y = -10;
        ImageObserver observer = null;
        boolean result = receiver.drawImage(img, x, y, observer);
        assertFalse(result);
    }

    @Test
    void nullImage() throws Exception {
        Image img = null;
        int x = 0;
        int y = 0;
        ImageObserver observer = null;
        assertThrows(NullPointerException.class, () -> receiver.drawImage(img, x, y, observer));
    }
}