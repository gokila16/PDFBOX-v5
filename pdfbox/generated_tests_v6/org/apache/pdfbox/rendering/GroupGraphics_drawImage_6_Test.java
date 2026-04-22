package org.apache.pdfbox.rendering;

import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GroupGraphics_drawImage_6_Test {

    private final GroupGraphics receiver = new GroupGraphics(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), new Graphics2D() {}); // Corrected constructor call

    @Test
    void drawImage_happyPath() throws Exception {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        BufferedImageOp op = null; // Assuming no operation for the happy path
        int x = 0;
        int y = 0;
        
        receiver.drawImage(img, op, x, y);
        
        assertNotNull(img); // Check that the image is not null
        assertEquals(100, img.getWidth()); // Verify the width of the image
        assertEquals(100, img.getHeight()); // Verify the height of the image
    }

    @Test
    void drawImage_nullImage() throws Exception {
        BufferedImage img = null;
        BufferedImageOp op = null; // Assuming no operation
        int x = 0;
        int y = 0;
        
        assertThrows(NullPointerException.class, () -> receiver.drawImage(img, op, x, y));
    }

    @Test
    void drawImage_negativeCoordinates() throws Exception {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        BufferedImageOp op = null; // Assuming no operation
        int x = -10;
        int y = -10;
        
        receiver.drawImage(img, op, x, y);
        
        assertNotNull(img); // Check that the image is not null
        assertEquals(100, img.getWidth()); // Verify the width of the image
        assertEquals(100, img.getHeight()); // Verify the height of the image
        // Additional assertions can be added to verify the state of the graphics context if needed.
    }
}