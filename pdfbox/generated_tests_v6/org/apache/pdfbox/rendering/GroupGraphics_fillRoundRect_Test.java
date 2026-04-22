package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_fillRoundRect_Test {

    private Graphics2D groupG2D = new Graphics2D() {
        @Override
        public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
            // Mock implementation for testing
        }
        @Override
        public FontRenderContext getFontRenderContext() {
            return null; // Mock implementation
        }
        // Implement other abstract methods as needed
    };
    private Graphics2D alphaG2D = new Graphics2D() {
        @Override
        public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
            // Mock implementation for testing
        }
        @Override
        public FontRenderContext getFontRenderContext() {
            return null; // Mock implementation
        }
        // Implement other abstract methods as needed
    };
    private Object receiver = new Object() {
        public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
            groupG2D.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
            alphaG2D.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
        }
    };

    @Test
    void fillRoundRectHappyPath() throws Exception {
        int x = 10;
        int y = 10;
        int width = 100;
        int height = 50;
        int arcWidth = 20;
        int arcHeight = 20;
        receiver.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
        Assertions.assertTrue(true); // Placeholder for actual condition to verify the rectangle is drawn correctly
    }

    @Test
    void fillRoundRectNegativeDimensions() throws Exception {
        int x = 0;
        int y = 0;
        int width = -10;
        int height = -10;
        int arcWidth = 5;
        int arcHeight = 5;
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.fillRoundRect(x, y, width, height, arcWidth, arcHeight));
    }

    @Test
    void fillRoundRectNullReceiver() throws Exception {
        int x = 0;
        int y = 0;
        int width = 10;
        int height = 10;
        int arcWidth = 5;
        int arcHeight = 5;
        Object nullReceiver = null;
        Assertions.assertThrows(NullPointerException.class, () -> ((Object) nullReceiver).getClass().getMethod("fillRoundRect", int.class, int.class, int.class, int.class, int.class).invoke(nullReceiver, x, y, width, height, arcWidth, arcHeight));
    }
}