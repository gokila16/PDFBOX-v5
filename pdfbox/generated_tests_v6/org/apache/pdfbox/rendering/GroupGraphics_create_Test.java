package org.apache.pdfbox.rendering;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_create_Test {

    private final BufferedImage groupImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final BufferedImage groupAlphaImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
    private final Graphics groupG2D = groupImage.getGraphics();
    private final Graphics alphaG2D = groupAlphaImage.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(groupImage, (Graphics2D) groupG2D, groupAlphaImage, (Graphics2D) alphaG2D);

    @Test
    void happyPathCreateGraphics() throws Exception {
        Graphics result = receiver.create();
        Assertions.assertTrue(result instanceof GroupGraphics, "Expected instance of GroupGraphics");
    }

    @Test
    void unsupportedOperationExceptionOnNonGraphics2D() throws Exception {
        Graphics nonGraphics2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB).getGraphics();
        Assertions.assertThrows(UnsupportedOperationException.class, () -> receiver.create());
    }

    @Test
    void nullGraphicsInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> receiver.create());
    }
}