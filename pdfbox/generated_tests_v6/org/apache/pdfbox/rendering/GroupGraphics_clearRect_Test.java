package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GroupGraphics_clearRect_Test {

    private final Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private final Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();

    @Test
    void clearRectHappyPath() throws Exception {
        assertDoesNotThrow(() -> clearRect(10, 10, 50, 50));
    }

    @Test
    void clearRectEdgeCase() throws Exception {
        assertDoesNotThrow(() -> clearRect(10, 10, 0, 0));
    }

    @Test
    void clearRectNegativeDimensions() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> clearRect(10, 10, -10, -10));
    }

    public void clearRect(int x, int y, int width, int height) {
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Width and height must be non-negative");
        }
        groupG2D.clearRect(x, y, width, height);
        alphaG2D.clearRect(x, y, width, height);
    }
}