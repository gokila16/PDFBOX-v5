package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SoftMask_createContext_Test {

    @Test
    public void createContextHappyPath() throws Exception {
        Paint paint = new Color(0, 0, 0); // Example paint, replace with actual paint object as needed
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        PaintContext ctx = paint.createContext(ColorModel.getRGBdefault(), deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(ctx);
    }

    @Test
    public void createContextWithNullHints() throws Exception {
        Paint paint = new Color(0, 0, 0); // Example paint, replace with actual paint object as needed
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = (RenderingHints) null; // Cast null to RenderingHints
        Assertions.assertThrows(NullPointerException.class, () -> paint.createContext(ColorModel.getRGBdefault(), deviceBounds, userBounds, xform, hints));
    }

    @Test
    public void createContextWithInvalidBounds() throws Exception {
        Paint paint = new Color(0, 0, 0); // Example paint, replace with actual paint object as needed
        Rectangle deviceBounds = new Rectangle(0, 0, -1, -1); // Invalid dimensions
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        PaintContext ctx = paint.createContext(ColorModel.getRGBdefault(), deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(ctx); // Assuming the method handles invalid bounds gracefully. Adjust based on actual behavior.
    }
}