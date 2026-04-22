package org.apache.pdfbox.rendering;

import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.TexturePaint;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class TilingPaint_createContext_Test {

    private Paint receiver;

    @BeforeEach
    void setUp() {
        receiver = new TexturePaint(new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB), new Rectangle(0, 0, 1, 1)); // Using TexturePaint as a placeholder
    }

    @Test
    void createContextHappyPath() throws Exception {
        ColorModel cm = ColorModel.getRGBdefault(); // Assuming a valid ColorModel
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        
        assertNotNull(result);
    }

    @Test
    void createContextWithNullColorModel() throws Exception {
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        assertThrows(NullPointerException.class, () -> receiver.createContext((ColorModel) null, deviceBounds, userBounds, xform, hints));
    }

    @Test
    void createContextWithNullDeviceBounds() throws Exception {
        ColorModel cm = ColorModel.getRGBdefault(); // Assuming a valid ColorModel
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        assertThrows(NullPointerException.class, () -> receiver.createContext(cm, (Rectangle) null, userBounds, xform, hints));
    }
}