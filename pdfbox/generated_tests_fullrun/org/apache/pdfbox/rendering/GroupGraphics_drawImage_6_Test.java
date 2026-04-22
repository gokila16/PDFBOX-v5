package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.Graphics2D; // Added import for Graphics2D

public class GroupGraphics_drawImage_6_Test { // Corrected class name

    @Test
    void drawImageWithNullImageAndOpDoesNotThrow() throws Exception {
        // Corrected instantiation of GroupGraphics using an available constructor
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        GroupGraphics receiver = new GroupGraphics(image, graphics);

        BufferedImage img = null;
        BufferedImageOp op = null;
        int x = 0;
        int y = 0;

        Assertions.assertDoesNotThrow(() -> receiver.drawImage(img, op, x, y));
    }
}