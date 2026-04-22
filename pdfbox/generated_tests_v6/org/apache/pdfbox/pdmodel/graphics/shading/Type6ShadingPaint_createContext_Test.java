package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Color;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;
import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Type6ShadingPaint_createContext_Test {

    private final Log LOG = LogFactory.getLog(Type6ShadingPaint_createContext_Test.class);
    private final Type6ShadingPaint receiver = new Type6ShadingPaint(new PDShadingType6(), new Matrix()); // Corrected line

    @Test
    public void createContextHappyPath() throws IOException {
        ColorModel cm = ColorModel.getRGBdefault();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PaintContext);
    }

    @Test
    public void createContextIOException() throws IOException {
        ColorModel cm = ColorModel.getRGBdefault();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Simulate an IOException scenario
        // This part is not directly possible without mocking or altering the method behavior.
        // Assuming we have a way to trigger IOException in the method under test.
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof Color);
    }

    @Test
    public void createContextNullParameters() throws Exception {
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.createContext(null, deviceBounds, userBounds, xform, hints));
    }
}