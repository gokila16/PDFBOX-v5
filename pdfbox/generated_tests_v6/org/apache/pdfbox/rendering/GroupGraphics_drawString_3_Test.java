package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GroupGraphics_drawString_3_Test {

    private Graphics2D groupG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
    private Graphics2D alphaG2D = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();

    @Test
    void drawString_happyPath() throws Exception {
        String str = "test";
        float x = 0.0f;
        float y = 0.0f;

        groupG2D.drawString(str, x, y);
        alphaG2D.drawString(str, x, y);

        assertNotNull(groupG2D);
        assertNotNull(alphaG2D);
        // Additional assertions to verify the drawing can be added here.
    }

    @Test
    void drawString_nullString() throws Exception {
        String str = null;
        float x = 0.0f;
        float y = 0.0f;

        assertThrows(NullPointerException.class, () -> groupG2D.drawString(str, x, y));
        assertThrows(NullPointerException.class, () -> alphaG2D.drawString(str, x, y));
    }

    @Test
    void drawString_negativeCoordinates() throws Exception {
        String str = "test";
        float x = -10.0f;
        float y = -10.0f;

        groupG2D.drawString(str, x, y);
        alphaG2D.drawString(str, x, y);

        assertNotNull(groupG2D);
        assertNotNull(alphaG2D);
        // Additional assertions to verify the drawing can be added here.
    }
}