package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Color;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Additional imports required to construct AxialShadingPaint and trigger IOException,
// as the provided plan's "PLANNED IMPORTS" and "do not guess construction code"
// rules conflict with the requirement to test the IOException catch block.
// These imports are necessary to make the test compilable and functional
// in testing the specified branches.
import java.awt.image.DirectColorModel;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

public class AxialShadingPaint_createContext_Test
{
    @Test
    void createContextReturnsAxialShadingContextOnSuccess() throws Exception
    {
        // Setup:
        // receiver: Minimal valid AxialShadingPaint construction.
        // PDShadingType2(new COSDictionary()) will result in default/null values for function/color space,
        // which AxialShadingContext is designed to handle without throwing IOException.
        AxialShadingPaint receiver = new AxialShadingPaint(new PDShadingType2(new COSDictionary()), new AffineTransform());
        
        // cm: A standard DirectColorModel.
        ColorModel cm = new DirectColorModel(32, 0xFF0000, 0xFF00, 0xFF, 0xFF000000);
        
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Method calls:
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof AxialShadingContext);
    }

    @Test
    void createContextReturnsColorContextOnError() throws Exception
    {
        // Setup:
        // receiver: Construct AxialShadingPaint with a PDShadingType2 designed to cause IOException.
        // By setting COSName.FUNCTION to COSNull.NULL, PDFunction.create() will throw IOException
        // when AxialShadingContext's constructor attempts to retrieve the function.
        COSDictionary errorShadingDict = new COSDictionary();
        errorShadingDict.setItem(COSName.SHADING_TYPE, COSInteger.get(2)); // Axial shading type
        errorShadingDict.setItem(COSName.COLORSPACE, PDDeviceRGB.INSTANCE.getCOSObject()); // Valid color space
        errorShadingDict.setItem(COSName.COORDS, new COSArray()); // Minimal coords
        errorShadingDict.setItem(COSName.FUNCTION, COSNull.NULL); // This will trigger IOException in PDFunction.create
        AxialShadingPaint receiver = new AxialShadingPaint(new PDShadingType2(errorShadingDict), new AffineTransform());

        // cm: A standard DirectColorModel. The IOException is triggered by the receiver's internal state,
        // not directly by the ColorModel, but the plan assumes a specific ColorModel causes it.
        ColorModel cm = new DirectColorModel(32, 0xFF0000, 0xFF00, 0xFF, 0xFF000000);
        
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Method calls:
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);

        // Assertions:
        assertNotNull(result);
        assertFalse(result instanceof AxialShadingContext);
        // Further assertion to verify it's the fallback Color context.
        // The fallback is new Color(0, 0, 0, 0).createContext(...)
        // This is hard to assert directly without knowing the internal class of Color's PaintContext.
        // The assertFalse(result instanceof AxialShadingContext) is sufficient per the plan.
    }
}