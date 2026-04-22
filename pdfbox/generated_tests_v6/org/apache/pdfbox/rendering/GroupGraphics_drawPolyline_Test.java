package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class GroupGraphics_drawPolyline_Test {

    private final Graphics2D receiver = new Graphics2D() {
        @Override
        public void drawPolyline(int[] xPoints, int[] yPoints, int nPoints) {
            // Implement necessary method for the test
        }

        @Override
        public FontRenderContext getFontRenderContext() {
            return null; // Provide a dummy implementation
        }

        // Implement other abstract methods from Graphics2D as needed
    }; // Assuming GroupGraphics is a subclass of Graphics2D

    @Test
    public void drawPolyline_happyPath() throws Exception {
        int[] xPoints = new int[]{0, 50, 100};
        int[] yPoints = new int[]{0, 50, 0};
        int nPoints = 3;
        assertDoesNotThrow(() -> receiver.drawPolyline(xPoints, yPoints, nPoints));
    }

    @Test
    public void drawPolyline_emptyArrays() throws Exception {
        int[] xPoints = new int[0];
        int[] yPoints = new int[0];
        int nPoints = 0;
        assertDoesNotThrow(() -> receiver.drawPolyline(xPoints, yPoints, nPoints));
    }

    @Test
    public void drawPolyline_nullXPoints() throws Exception {
        int[] yPoints = new int[]{0, 50, 0};
        int nPoints = 3;
        assertThrows(NullPointerException.class, () -> receiver.drawPolyline(null, yPoints, nPoints));
    }
}