package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GroupGraphics_translate_1_Test {

    @Test
    void translateHappyPath() throws Exception {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D groupG2D = image.createGraphics();
        Graphics2D alphaG2D = image.createGraphics();
        ReceiverClass receiver = new ReceiverClass(groupG2D, alphaG2D); // TODO: replace with actual receiver class
        double tx = 10.0;
        double ty = 5.0;
        
        receiver.translate(tx, ty);
        
        double expectedX = 10.0; // TODO: define expectedX
        double expectedY = 5.0; // TODO: define expectedY
        assertEquals(expectedX, groupG2D.getTransform().getTranslateX());
        assertEquals(expectedY, groupG2D.getTransform().getTranslateY());
    }

    @Test
    void translateEdgeCase() throws Exception {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D groupG2D = image.createGraphics();
        Graphics2D alphaG2D = image.createGraphics();
        ReceiverClass receiver = new ReceiverClass(groupG2D, alphaG2D); // TODO: replace with actual receiver class
        double tx = 0.0;
        double ty = 0.0;
        
        receiver.translate(tx, ty);
        
        double initialX = 0.0; // TODO: define initialX
        double initialY = 0.0; // TODO: define initialY
        assertEquals(initialX, groupG2D.getTransform().getTranslateX());
        assertEquals(initialY, groupG2D.getTransform().getTranslateY());
    }

    @Test
    void translateNegativeValues() throws Exception {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D groupG2D = image.createGraphics();
        Graphics2D alphaG2D = image.createGraphics();
        ReceiverClass receiver = new ReceiverClass(groupG2D, alphaG2D); // TODO: replace with actual receiver class
        double tx = -10.0;
        double ty = -5.0;
        
        receiver.translate(tx, ty);
        
        double expectedNegativeX = -10.0; // TODO: define expectedNegativeX
        double expectedNegativeY = -5.0; // TODO: define expectedNegativeY
        assertEquals(expectedNegativeX, groupG2D.getTransform().getTranslateX());
        assertEquals(expectedNegativeY, groupG2D.getTransform().getTranslateY());
    }
}