package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class GroupGraphics_drawRoundRect_Test {

    @Test
    void drawRoundRect_validParameters_delegatesCalls() throws Exception {
        // Instantiate BufferedImage and Graphics2D for the GroupGraphics constructor.
        // Using a minimal image size for testing purposes.
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        GroupGraphics receiver = new GroupGraphics(bufferedImage, graphics2D);
        int x = 0;
        int y = 0;
        int width = 0;
        int height = 0;
        int arcWidth = 0;
        int arcHeight = 0;

        // The call is wrapped in assertDoesNotThrow to verify execution without exceptions.
        Assertions.assertDoesNotThrow(() -> receiver.drawRoundRect(x, y, width, height, arcWidth, arcHeight));
    }
}