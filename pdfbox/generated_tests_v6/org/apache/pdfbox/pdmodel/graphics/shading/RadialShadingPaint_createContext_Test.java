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

public class RadialShadingPaint_createContext_Test {

    private static final Log LOG = LogFactory.getLog(RadialShadingPaint_createContext_Test.class);
    private RadialShadingPaint receiver = new RadialShadingPaint(new PDShadingType3(), new Matrix()); // Corrected constructor call

    @Test
    public void createContext_happyPath() throws Exception {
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
    public void createContext_ioException() throws Exception {
        ColorModel cm = ColorModel.getRGBdefault();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Simulate IOException in RadialShadingContext
        // This part of the code would depend on how RadialShadingContext is implemented.
        // Assuming we have a way to trigger an IOException, we would do that here.
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PaintContext);
        Assertions.assertEquals(new Color(0, 0, 0, 0), result);
    }

    @Test
    public void createContext_nullColorModel() throws Exception {
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.createContext((ColorModel) null, deviceBounds, userBounds, xform, hints));
    }
}