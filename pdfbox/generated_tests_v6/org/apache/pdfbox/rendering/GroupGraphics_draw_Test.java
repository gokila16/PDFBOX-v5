package org.apache.pdfbox.rendering;

import java.awt.Shape;
import java.awt.Rectangle;
import java.awt.Graphics2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GroupGraphics_draw_Test {

    private final BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D groupG2D = image.createGraphics();
    private final Graphics2D alphaG2D = image.createGraphics();
    private final GroupGraphics receiver = new GroupGraphics(image, groupG2D, image, alphaG2D);

    @Test
    public void drawValidShape() throws Exception {
        Shape s = new Rectangle(10, 10, 50, 50);
        Assertions.assertDoesNotThrow(() -> receiver.draw(s));
    }

    @Test
    public void drawNullShape() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> receiver.draw(null));
    }

    @Test
    public void drawEmptyShape() throws Exception {
        Shape s = new Rectangle(0, 0, 0, 0);
        Assertions.assertDoesNotThrow(() -> receiver.draw(s));
    }
}