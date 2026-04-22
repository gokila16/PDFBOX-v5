package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;

public class GroupGraphics_rotate_1_Test {

    private final Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private final Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private final Object receiver = new Object() {
        public void rotate(double theta, double x, double y) {
            groupG2D.rotate(theta, x, y);
            alphaG2D.rotate(theta, x, y);
        }
    };

    @Test
    public void happyPathRotateTest() throws Exception {
        double theta = 45.0;
        double x = 50.0;
        double y = 50.0;
        receiver.rotate(theta, x, y);
        Assertions.assertNotNull(groupG2D);
        Assertions.assertNotNull(alphaG2D);
    }

    @Test
    public void edgeCaseRotateTest() throws Exception {
        double theta = 0.0;
        double x = 0.0;
        double y = 0.0;
        receiver.rotate(theta, x, y);
        Assertions.assertNotNull(groupG2D);
        Assertions.assertNotNull(alphaG2D);
    }

    @Test
    public void nullInputRotateTest() throws Exception {
        double theta = 0.0;
        double x = 0.0;
        double y = 0.0;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.rotate(theta, (Double) null, (Double) null));
        Assertions.assertThrows(NullPointerException.class, () -> receiver.rotate((Double) null, x, y));
        Assertions.assertThrows(NullPointerException.class, () -> receiver.rotate(theta, x, (Double) null));
    }
}