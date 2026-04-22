package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.image.BufferedImage;
import java.awt.GraphicsEnvironment;

class GroupGraphics {
    Graphics2D groupG2D;
    Graphics2D alphaG2D;

    public void dispose() {
        groupG2D.dispose();
        alphaG2D.dispose();
    }
}

public class GroupGraphics_dispose_Test {

    @Test
    void disposeHappyPath() throws Exception {
        GraphicsConfiguration graphicsConfiguration = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultConfiguration();
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        
        GroupGraphics receiver = new GroupGraphics();
        receiver.groupG2D = graphics2D;
        receiver.alphaG2D = graphics2D;

        receiver.dispose();
    }

    @Test
    void disposeWithNullGraphics() throws Exception {
        GroupGraphics receiver = new GroupGraphics();
        receiver.groupG2D = null;
        
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        receiver.alphaG2D = bufferedImage.createGraphics();

        Assertions.assertThrows(NullPointerException.class, () -> receiver.dispose());
    }

    @Test
    void disposeMultipleCalls() throws Exception {
        GraphicsConfiguration graphicsConfiguration = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultConfiguration();
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        
        GroupGraphics receiver = new GroupGraphics();
        receiver.groupG2D = graphics2D;
        receiver.alphaG2D = graphics2D;

        receiver.dispose();
        receiver.dispose();
    }
}