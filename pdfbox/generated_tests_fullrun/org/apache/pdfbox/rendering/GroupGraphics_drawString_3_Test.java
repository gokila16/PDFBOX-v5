package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class GroupGraphics_drawString_3_Test {

    @Test
    public void drawString_validString_noExceptionThrown() throws Exception {
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        org.apache.pdfbox.rendering.GroupGraphics receiver = new org.apache.pdfbox.rendering.GroupGraphics(image, g2d);

        String str = "test";
        float x = 0.0f;
        float y = 0.0f;

        receiver.drawString(str, x, y);
        // No explicit assertion needed; the test passes if no exception is thrown,
        // implicitly verifying the successful execution path.
    }

    @Test
    public void drawString_nullString_throwsNullPointerException() {
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        org.apache.pdfbox.rendering.GroupGraphics receiver = new org.apache.pdfbox.rendering.GroupGraphics(image, g2d);

        String str = null;
        float x = 0.0f;
        float y = 0.0f;

        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawString(str, x, y));
        // assertThrows(NullPointerException.class) is successful.
    }
}