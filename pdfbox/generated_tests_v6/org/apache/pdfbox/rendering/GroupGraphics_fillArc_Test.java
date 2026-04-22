package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GroupGraphics_fillArc_Test {

    private class Receiver {
        private Graphics2D groupG2D;
        private Graphics2D alphaG2D;

        public Receiver(Graphics2D groupG2D, Graphics2D alphaG2D) {
            this.groupG2D = groupG2D;
            this.alphaG2D = alphaG2D;
        }

        public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
            groupG2D.fillArc(x, y, width, height, startAngle, arcAngle);
            alphaG2D.fillArc(x, y, width, height, startAngle, arcAngle);
        }
    }

    @Test
    void fillArcHappyPath() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Receiver receiver = new Receiver(groupG2D, alphaG2D);
        int x = 0;
        int y = 0;
        int width = 100;
        int height = 100;
        int startAngle = 0;
        int arcAngle = 90;
        assertDoesNotThrow(() -> receiver.fillArc(x, y, width, height, startAngle, arcAngle));
    }

    @Test
    void fillArcNegativeDimensions() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Receiver receiver = new Receiver(groupG2D, alphaG2D);
        int x = 0;
        int y = 0;
        int width = -100;
        int height = -100;
        int startAngle = 0;
        int arcAngle = 90;
        // Correcting the test to check for IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            receiver.fillArc(x, y, width, height, startAngle, arcAngle);
        });
    }

    @Test
    void fillArcZeroDimensions() throws Exception {
        Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        Receiver receiver = new Receiver(groupG2D, alphaG2D);
        int x = 0;
        int y = 0;
        int width = 0;
        int height = 0;
        int startAngle = 0;
        int arcAngle = 90;
        assertDoesNotThrow(() -> receiver.fillArc(x, y, width, height, startAngle, arcAngle));
    }
}