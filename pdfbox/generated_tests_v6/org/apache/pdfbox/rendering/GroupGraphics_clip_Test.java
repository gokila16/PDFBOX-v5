package org.apache.pdfbox.rendering;

import java.awt.Shape;
import java.awt.Rectangle;
import java.awt.Graphics2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GroupGraphics_clip_Test {

    private GroupGraphics receiver = new GroupGraphics(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics());
    private Graphics2D groupG2D = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private Graphics2D alphaG2D = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();

    @Test
    public void clipWithValidShape() throws Exception {
        Shape s = new Rectangle(0, 0, 100, 100);
        receiver.clip(s);
        Assertions.assertNotNull(receiver);
        Assertions.assertTrue(groupG2D.getClip() != null);
        Assertions.assertTrue(alphaG2D.getClip() != null);
    }

    @Test
    public void clipWithNullShape() throws Exception {
        Shape s = null;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.clip(s));
        Assertions.assertNotNull(receiver);
    }

    @Test
    public void clipWithEmptyShape() throws Exception {
        Shape s = new Rectangle(0, 0, 0, 0);
        receiver.clip(s);
        Assertions.assertNotNull(receiver);
        Assertions.assertFalse(groupG2D.getClip() != null);
        Assertions.assertFalse(alphaG2D.getClip() != null);
    }
}