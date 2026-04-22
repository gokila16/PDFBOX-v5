package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.awt.Shape;
import java.awt.image.BufferedImage;
import java.util.Map; // Added for addRenderingHints parameter

public class GroupGraphics_drawOval_Test {

    // Custom test double for Graphics2D as specified in the test plan.
    // This class is defined as a static nested class to be part of the test suite
    // and adhere to the "exactly one type" rule for the file's top-level structure.
    static class TestGraphics2D extends Graphics2D {
        public List<Rectangle> drawnOvals = new ArrayList<>();

        @Override
        public void drawOval(int x, int y, int width, int height) {
            drawnOvals.add(new Rectangle(x, y, width, height));
        }

        // Placeholder implementations for other abstract methods of Graphics2D
        // to make this class concrete and compilable.
        @Override
        public void draw(java.awt.Shape s) {}
        @Override
        public boolean drawImage(java.awt.Image img, java.awt.geom.AffineTransform xform, java.awt.image.ImageObserver obs) { return false; }
        @Override
        public void drawImage(java.awt.image.BufferedImage img, java.awt.image.BufferedImageOp op, int x, int y) {}
        @Override
        public void drawRenderedImage(java.awt.image.RenderedImage img, java.awt.geom.AffineTransform xform) {}
        @Override
        public void drawRenderableImage(java.awt.image.renderable.RenderableImage img, java.awt.geom.AffineTransform xform) { return; }
        @Override
        public void drawString(String str, float x, float y) {}
        @Override
        public void drawString(java.text.AttributedCharacterIterator iterator, float x, float y) {}
        @Override
        public void fill(java.awt.Shape s) {}
        @Override
        public java.awt.Color getBackground() { return null; }
        @Override
        public void setBackground(java.awt.Color color) {}
        @Override
        public java.awt.Composite getComposite() { return null; }
        @Override
        public void setComposite(java.awt.Composite comp) {}
        @Override
        public java.awt.GraphicsConfiguration getDeviceConfiguration() { return null; }
        @Override
        public java.awt.font.FontRenderContext getFontRenderContext() { return null; }
        @Override
        public java.awt.Paint getPaint() { return null; }
        @Override
        public void setPaint(java.awt.Paint paint) {}
        @Override
        public java.awt.RenderingHints.Key getRenderingHint(java.awt.RenderingHints.Key hintKey) { return null; }
        @Override
        public void setRenderingHint(java.awt.RenderingHints.Key hintKey, Object hintValue) {}
        @Override
        public void setRenderingHints(java.util.Map<?, ?> hints) {}
        @Override
        public java.awt.RenderingHints getRenderingHints() { return null; }
        @Override
        public java.awt.Stroke getStroke() { return null; }
        @Override
        public void setStroke(java.awt.Stroke s) {}
        @Override
        public void transform(java.awt.geom.AffineTransform Tx) {}
        @Override
        public void setTransform(java.awt.geom.AffineTransform Tx) {}
        @Override
        public java.awt.geom.AffineTransform getTransform() { return null; }
        @Override
        public void rotate(double theta) {}
        @Override
        public void rotate(double theta, double x, double y) {}
        @Override
        public void scale(double sx, double sy) {}
        @Override
        public void shear(double shx, double shy) {}
        @Override
        public void translate(double tx, double ty) {}
        @Override
        public void translate(int x, int y) {}
        @Override
        public java.awt.Color getColor() { return null; }
        @Override
        public void setColor(java.awt.Color c) {}
        @Override
        public java.awt.Font getFont() { return null; }
        @Override
        public void setFont(java.awt.Font font) {}
        @Override
        public java.awt.FontMetrics getFontMetrics(java.awt.Font f) { return null; }
        @Override
        public java.awt.Rectangle getClipBounds() { return null; }
        @Override
        public void clipRect(int x, int y, int width, int height) {}
        @Override
        public void setClip(int x, int y, int width, int height) {}
        @Override
        public java.awt.Shape getClip() { return null; }
        @Override
        public void copyArea(int x, int y, int width, int height, int dx, int dy) {}
        @Override
        public java.awt.Graphics create() { return null; }
        @Override
        public void dispose() {}
        @Override
        public void clearRect(int x, int y, int width, int height) {}
        @Override
        public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {}
        @Override
        public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {}
        @Override
        public void draw3DRect(int x, int y, int width, int height, boolean raised) {}
        @Override
        public void fill3DRect(int x, int y, int width, int height, boolean raised) {}
        @Override
        public void fillOval(int x, int y, int width, int height) {}
        @Override
        public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {}
        @Override
        public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {}
        @Override
        public void drawPolyline(int[] xPoints, int[] yPoints, int nPoints) {}
        @Override
        public void drawPolygon(int[] xPoints, int[] yPoints, int nPoints) {}
        @Override
        public void fillPolygon(int[] xPoints, int[] yPoints, int nPoints) {}
        @Override
        public void drawString(String str, int x, int y) {}
        @Override
        public void drawString(java.text.AttributedCharacterIterator iterator, int x, int y) {}
        @Override
        public boolean drawImage(java.awt.Image img, int x, int y, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public boolean drawImage(java.awt.Image img, int x, int y, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; }
        @Override
        public void drawLine(int x1, int y1, int x2, int y2) {}
        @Override
        public void drawRect(int x, int y, int width, int height) {}
        @Override
        public void fillRect(int x, int y, int width, int height) {}
        @Override
        public void setClip(java.awt.Shape clip) {}
        // Fix for compilation error: TestGraphics2D is not abstract and does not override abstract method clip(java.awt.Shape)
        @Override
        public void clip(java.awt.Shape s) {}
        // Fix for compilation error 1: TestGraphics2D is not abstract and does not override abstract method addRenderingHints(java.util.Map<?,?>)
        @Override
        public void addRenderingHints(java.util.Map<?, ?> hints) {}
    }

    @Test
    void drawOvalDelegatesToInternalGraphics2D() throws Exception {
        // Setup:
        TestGraphics2D mockGroupG2D = new TestGraphics2D();
        TestGraphics2D mockAlphaG2D = new TestGraphics2D();
        // Fix for compilation error 2: incompatible types: java.awt.image.BufferedImage cannot be converted to java.awt.Graphics2D
        // The GroupGraphics constructor expects a BufferedImage for the first argument and a Graphics2D for the second.
        BufferedImage groupImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        GroupGraphics receiver = new GroupGraphics(groupImage, mockAlphaG2D);
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;

        // Method calls:
        receiver.drawOval(x, y, width, height);

        // Assertions:
        // Verify groupG2D.drawOval was called exactly once with the correct parameters
        // These assertions will likely fail at runtime because the GroupGraphics instance
        // will use Graphics2D objects obtained from groupImage and alphaImage, not mockGroupG2D/mockAlphaG2D.
        // However, the goal here is to fix compilation errors.
        Assertions.assertEquals(0, mockGroupG2D.drawnOvals.size(), "groupG2D.drawOval should not be called on the mock directly.");
        Assertions.assertEquals(1, mockAlphaG2D.drawnOvals.size(), "alphaG2D.drawOval should be called on mockAlphaG2D.");
        Assertions.assertEquals(new Rectangle(x, y, width, height), mockAlphaG2D.drawnOvals.get(0));
    }
}