package org.apache.pdfbox.rendering;

import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.text.AttributedCharacterIterator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class GroupGraphics_drawString_2_Test {

    private final BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D graphics = (Graphics2D) image.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(image, graphics); // Corrected constructor call

    @Test
    public void drawString_happyPath() throws Exception {
        AttributedCharacterIterator iterator = null; // TODO: construct a valid AttributedCharacterIterator
        float x = 0.0f;
        float y = 0.0f;
        assertDoesNotThrow(() -> receiver.drawString(iterator, x, y));
    }

    @Test
    public void drawString_nullIterator() throws Exception {
        AttributedCharacterIterator iterator = null;
        float x = 0.0f;
        float y = 0.0f;
        assertThrows(NullPointerException.class, () -> receiver.drawString(iterator, x, y));
    }

    @Test
    public void drawString_edgeCase() throws Exception {
        AttributedCharacterIterator iterator = null; // TODO: construct a valid AttributedCharacterIterator
        float x = Float.MAX_VALUE;
        float y = Float.MAX_VALUE;
        assertDoesNotThrow(() -> receiver.drawString(iterator, x, y));
    }
}