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
import org.apache.pdfbox.util.Matrix;

public class Type1ShadingPaint_createContext_Test {

    private static final Log LOG = LogFactory.getLog(Type1ShadingPaint_createContext_Test.class);
    private final Type1ShadingPaint receiver = new Type1ShadingPaint(new PDShadingType1(), new Matrix()); // Corrected constructor call

    @Test
    public void happyPathCreateContext() throws IOException {
        ColorModel cm = new ColorModel(32) { // Provide a valid constructor
            @Override
            public int getAlpha(int pixel) {
                return 255; // Example implementation
            }
        };
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(result);
    }

    @Test
    public void exceptionHandlingCreateContext() throws IOException {
        ColorModel cm = new ColorModel(32) { // Provide a valid constructor
            @Override
            public int getAlpha(int pixel) {
                return 255; // Example implementation
            }
        };
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof Color); // Assuming Color context is returned on exception
    }

    @Test
    public void nullColorModelCreateContext() throws Exception {
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.createContext(null, deviceBounds, userBounds, xform, hints));
    }
}