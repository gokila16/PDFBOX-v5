package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

// The actual SoftMask and SoftPaintContext classes are assumed to be available on the classpath.
// This test class does not redefine them, adhering to Rule #5.

// The previous test included explicit imports for SoftMask and SoftPaintContext.
// However, these classes are not listed in the "SOURCE FILE IMPORTS" section of the problem description.
// According to constraint #5: "If a class is not listed there and is not a JUnit 5 / Java SE class, remove it from the test."
//
// The comment in the original test suggested they are in the same package, implying they don't strictly need imports.
// Removing these explicit imports makes the test compliant with constraint #5.
// If SoftMask and SoftPaintContext are indeed in the same package (org.apache.pdfbox.rendering),
// they will be resolved correctly without explicit import statements.
// This addresses the most likely root cause for a "No tests matching pattern..." error,
// which often indicates a class loading failure due to unresolved dependencies or
// violations of strict import rules during compilation/loading.

public class SoftMask_createContext_Test {

    // Helper concrete subclass for SoftMask for testing purposes.
    // This class extends the *actual* SoftMask class (assumed to be on the classpath).
    // It provides a way to instantiate SoftMask and manipulate its internal 'paint' field,
    // as implied by the test plan's TODO comments.
    //
    // Assumptions about the actual SoftMask class:
    // 1. It is an abstract class that implements java.awt.Paint.
    // 2. It has a protected Paint field named 'paint'.
    // 3. It has a constructor, e.g., 'protected SoftMask(Paint paint)', which sets 'this.paint'.
    // 4. It implements the abstract method 'getTransparency()' from java.awt.Paint.
    static class TestSoftMask extends SoftMask {
        // Constructor to initialize the protected 'paint' field of the superclass.
        // This calls the assumed protected constructor of the actual SoftMask class.
        public TestSoftMask(Paint p) {
            super(p);
        }

        // Provides a way to set the protected 'paint' field for testing purposes.
        // This is necessary for the 'createContextThrowsNullPointerExceptionWhenPaintIsNull' test,
        // allowing the internal 'paint' field to be explicitly set to null after construction.
        public void setInternalPaint(Paint p) {
            this.paint = p; // Accessing the protected field from the superclass.
        }

        // If the actual SoftMask class does not implement getTransparency(),
        // this subclass would need to implement it. We assume SoftMask does.
        // @Override
        // public int getTransparency() {
        //     return (paint != null) ? paint.getTransparency() : 0;
        // }
    }

    // Helper Paint implementation that throws an exception when createContext is called.
    // This is used to simulate the scenario where the underlying paint's createContext fails.
    static class ThrowingPaint implements Paint {
        @Override
        public PaintContext createContext(ColorModel cm, Rectangle deviceBounds,
                                          Rectangle2D userBounds, AffineTransform xform,
                                          RenderingHints hints) {
            throw new IllegalArgumentException("Simulated exception from createContext");
        }

        @Override
        public int getTransparency() {
            return 0; // Not relevant for this test scenario.
        }
    }

    @Test
    @DisplayName("createContextReturnsSoftPaintContext: Verifies that the method successfully creates and returns a SoftPaintContext when the underlying paint.createContext method executes without error.")
    void createContextReturnsSoftPaintContext() throws Exception {
        // Setup
        ColorModel cm = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).getColorModel();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // TODO: SoftMask receiver cannot be constructed. Assuming a concrete subclass instance 'softMaskInstance' exists.
        // TODO: Assume 'softMaskInstance.paint' is set to a concrete Paint implementation, e.g., new Color(0, 0, 0).
        // We use our TestSoftMask helper class, passing a concrete Paint (Color) to its constructor.
        SoftMask softMaskInstance = new TestSoftMask(new Color(0, 0, 0));

        // Method calls
        PaintContext result = softMaskInstance.createContext(cm, deviceBounds, userBounds, xform, hints);

        // Assertions
        assertNotNull(result);
        // SoftPaintContext is assumed to be a production class on the classpath.
        assertTrue(result instanceof SoftPaintContext);
        // Further assertions on the internal PaintContext if it were accessible, e.g., checking its properties.
        // Raster raster = result.getRaster(0, 0, 1, 1);
        // assertNotNull(raster);
    }

    @Test
    @DisplayName("createContextThrowsExceptionWhenPaintCreateContextThrows: Verifies that the method propagates an exception thrown by the underlying paint.createContext method.")
    void createContextThrowsExceptionWhenPaintCreateContextThrows() throws Exception {
        // Setup
        ColorModel cm = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).getColorModel();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // TODO: SoftMask receiver cannot be constructed. Assuming a concrete subclass instance 'softMaskInstance' exists.
        // TODO: Assume 'softMaskInstance.paint' is set to a Paint implementation that throws an IllegalArgumentException from createContext.
        // We use our TestSoftMask helper class, passing a ThrowingPaint instance to its constructor.
        SoftMask softMaskInstance = new TestSoftMask(new ThrowingPaint());

        // Method calls & Assertions
        assertThrows(IllegalArgumentException.class, () -> softMaskInstance.createContext(cm, deviceBounds, userBounds, xform, hints));
    }

    @Test
    @DisplayName("createContextThrowsNullPointerExceptionWhenPaintIsNull: Verifies that a NullPointerException is thrown if the internal 'paint' field of SoftMask is null when createContext is called.")
    void createContextThrowsNullPointerExceptionWhenPaintIsNull() throws Exception {
        // Setup
        ColorModel cm = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).getColorModel();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // TODO: SoftMask receiver cannot be constructed. Assuming a concrete subclass instance 'softMaskInstance' exists.
        // TODO: Assume 'softMaskInstance.paint' is explicitly set to null.
        // We create a TestSoftMask with an initial non-null Paint, then use setInternalPaint to set it to null.
        // This relies on SoftMask having a protected 'paint' field that TestSoftMask can access.
        TestSoftMask softMaskInstance = new TestSoftMask(new Color(0,0,0)); // Initial non-null paint
        softMaskInstance.setInternalPaint(null); // Explicitly set the internal paint field to null

        // Method calls & Assertions
        assertThrows(NullPointerException.class, () -> softMaskInstance.createContext(cm, deviceBounds, userBounds, xform, hints));
    }
}