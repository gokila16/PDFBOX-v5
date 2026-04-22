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

public class AxialShadingPaint_createContext_Test {

    private final Log LOG = LogFactory.getLog(AxialShadingPaint_createContext_Test.class);
    private final AxialShadingPaint receiver = new AxialShadingPaint(new PDShadingType2(), new Matrix()); // Corrected constructor call

    @Test
    public void createContextHappyPath() throws Exception {
        ColorModel cm = new ColorModel(32) {}; // Placeholder for actual ColorModel implementation
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext context = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(context);
    }

    @Test
    public void createContextIOException() throws Exception {
        ColorModel cm = new ColorModel(32) {}; // Placeholder for actual ColorModel implementation
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext context = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(context);
        Assertions.assertTrue(context instanceof Color); // Assuming Color context is returned
    }

    @Test
    public void createContextNullPointerException() throws Exception {
        ColorModel cm = null;
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.createContext(cm, deviceBounds, userBounds, xform, hints));
    }
}