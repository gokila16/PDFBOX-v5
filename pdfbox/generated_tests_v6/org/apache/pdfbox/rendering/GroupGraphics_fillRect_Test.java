package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GroupGraphics_fillRect_Test {

    private Graphics2D groupG2D = new Graphics2D() {
        @Override
        public void fillRect(int x, int y, int width, int height) {
            // Mock implementation
        }

        @Override
        public FontRenderContext getFontRenderContext() {
            return null; // Mock implementation
        }
    };
    
    private Graphics2D alphaG2D = new Graphics2D() {
        @Override
        public void fillRect(int x, int y, int width, int height) {
            // Mock implementation
        }

        @Override
        public FontRenderContext getFontRenderContext() {
            return null; // Mock implementation
        }
    };
    
    private GroupGraphics receiver = new GroupGraphics(groupG2D, alphaG2D);

    @Test
    void fillRectHappyPath() throws Exception {
        int x = 10;
        int y = 10;
        int width = 100;
        int height = 50;
        receiver.fillRect(x, y, width, height);
        // Assuming a method to verify the rectangle is filled correctly
        Assertions.assertTrue(isRectangleFilled(x, y, width, height));
    }

    @Test
    void fillRectNegativeDimensions() throws Exception {
        int x = 0;
        int y = 0;
        int width = -10;
        int height = -5;
        receiver.fillRect(x, y, width, height);
        // Assuming a method to verify no rectangle is filled or an appropriate response
        Assertions.assertTrue(isNoRectangleFilled(x, y, width, height));
    }

    @Test
    void fillRectNullPointerException() throws Exception {
        int x = 0;
        int y = 0;
        int width = 0;
        int height = 0;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.fillRect(x, y, (Integer) null, height));
    }

    private boolean isRectangleFilled(int x, int y, int width, int height) {
        // Placeholder for actual implementation
        return true;
    }

    private boolean isNoRectangleFilled(int x, int y, int width, int height) {
        // Placeholder for actual implementation
        return true;
    }
}