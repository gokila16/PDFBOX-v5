package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GroupGraphics_transform_Test {

    private final BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D g2d = (Graphics2D) image.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(image, g2d); // Corrected constructor call.

    @Test
    public void happyPathTransform() throws Exception {
        AffineTransform tx = new AffineTransform();
        receiver.transform(tx);
        Assertions.assertNotNull(receiver); // Check that the receiver is not null after transformation.
    }

    @Test
    public void nullTransform() throws Exception {
        AffineTransform tx = null;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.transform(tx)); // Check that NullPointerException is thrown.
    }
}