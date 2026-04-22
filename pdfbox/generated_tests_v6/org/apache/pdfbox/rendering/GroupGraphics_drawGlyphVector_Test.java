package org.apache.pdfbox.rendering;

import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GroupGraphics_drawGlyphVector_Test {

    private final BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    private final Graphics2D graphics = (Graphics2D) image.getGraphics();
    private final GroupGraphics receiver = new GroupGraphics(image, graphics);

    @Test
    public void drawGlyphVector_happyPath() throws Exception {
        GlyphVector g = createValidGlyphVector();
        float x = 0.0f;
        float y = 0.0f;
        assertDoesNotThrow(() -> receiver.drawGlyphVector(g, x, y));
    }

    @Test
    public void drawGlyphVector_nullGlyphVector() throws Exception {
        GlyphVector g = null;
        float x = 0.0f;
        float y = 0.0f;
        assertThrows(NullPointerException.class, () -> receiver.drawGlyphVector(g, x, y));
    }

    @Test
    public void drawGlyphVector_negativeCoordinates() throws Exception {
        GlyphVector g = createValidGlyphVector();
        float x = -10.0f;
        float y = -20.0f;
        assertDoesNotThrow(() -> receiver.drawGlyphVector(g, x, y));
    }

    private GlyphVector createValidGlyphVector() {
        Font font = new Font("Arial", Font.PLAIN, 12);
        return font.createGlyphVector(new FontRenderContext(null, true, true), "Test");
    }
}