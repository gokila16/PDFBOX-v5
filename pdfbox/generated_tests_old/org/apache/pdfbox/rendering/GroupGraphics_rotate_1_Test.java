package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;
import java.awt.font.FontRenderContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroupGraphics_rotate_1_Test {

    private GroupGraphics groupGraphics;
    private MockGraphics2D mockGraphics;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to pass to GroupGraphics
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGraphics = new MockGraphics2D(bufferedImage.createGraphics());
        groupGraphics = new GroupGraphics(bufferedImage, mockGraphics);
    }

    @Test
    void testRotate() {
        double rotationAngle = Math.toRadians(90); // Rotate 90 degrees
        double pivotX = 50;
        double pivotY = 50;

        // Perform the rotation
        groupGraphics.rotate(rotationAngle, pivotX, pivotY);

        // Verify the transformation
        AffineTransform expectedTransform = AffineTransform.getRotateInstance(rotationAngle, pivotX, pivotY);
        AffineTransform actualTransform = mockGraphics.getTransform();

        assertEquals(expectedTransform, actualTransform, "The graphics context should be rotated correctly.");
    }

    // Mock class to simulate Graphics2D behavior
    private static class MockGraphics2D extends Graphics2D {
        private AffineTransform transform = new AffineTransform();
        private final Graphics2D delegate;

        public MockGraphics2D(Graphics2D delegate) {
            this.delegate = delegate;
        }

        @Override
        public void rotate(double theta, double x, double y) {
            transform.rotate(theta, x, y);
            delegate.rotate(theta, x, y); // Call the delegate to maintain behavior
        }

        public AffineTransform getTransform() {
            return transform;
        }

        // Implement other abstract methods as needed
        @Override
        public void draw(java.awt.Shape s) {
            delegate.draw(s);
        }

        @Override
        public void fill(java.awt.Shape s) {
            delegate.fill(s);
        }

        @Override
        public void setPaint(java.awt.Paint paint) {
            delegate.setPaint(paint);
        }

        @Override
        public void setStroke(java.awt.Stroke s) {
            delegate.setStroke(s);
        }

        @Override
        public java.awt.Font getFont() {
            return delegate.getFont();
        }

        @Override
        public void setFont(java.awt.Font font) {
            delegate.setFont(font);
        }

        @Override
        public java.awt.FontMetrics getFontMetrics(java.awt.Font f) {
            return delegate.getFontMetrics(f);
        }

        @Override
        public void dispose() {
            delegate.dispose();
        }

        @Override
        public FontRenderContext getFontRenderContext() {
            return delegate.getFontRenderContext(); // Implementing the missing method
        }

        // Implement other abstract methods as needed...
        // You may need to implement more methods depending on your usage
    }
}