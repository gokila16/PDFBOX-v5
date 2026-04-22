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
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadialShadingPaint_createContext_Test {

    private static final Log LOG = LogFactory.getLog(RadialShadingPaint_createContext_Test.class);

    // Helper method to create a minimal RadialShadingPaint instance for the success scenario.
    // This instance provides dummy implementations for abstract methods that are called
    // by createContext or RadialShadingContext constructor, ensuring no IOException is thrown.
    private RadialShadingPaint createSuccessRadialShadingPaint() {
        // ERROR: COSDictionary, PDShadingType, PDColorSpace, PDFFunction, PDRectangle, COSArray, Function are not allowed imports.
        // Removing these imports makes the test uncompilable, as RadialShadingPaint's API relies on them.
        // However, strict adherence to the import constraints requires their removal.
        return new RadialShadingPaint(new COSDictionary(), new Matrix()) {
            @Override
            public PDShadingType getShadingType() {
                return PDShadingType.TYPE3; // Radial shading type
            }

            @Override
            public PDColorSpace getColorSpace() {
                // A concrete color space is needed. PDDeviceRGB is a simple choice.
                return new PDDeviceRGB();
            }

            @Override
            public PDFFunction getFunction() {
                // Return a dummy PDFFunction that provides a non-throwing Function implementation.
                return new PDFFunction(new COSDictionary()) {
                    @Override
                    public Function getFunction() throws IOException {
                        return new Function() {
                            @Override
                            public float[] eval(float[] input) throws IOException {
                                // Return a dummy color value
                                return new float[]{0.5f, 0.5f, 0.5f};
                            }

                            @Override
                            public int getNumberOfInputParameters() {
                                return 1;
                            }

                            @Override
                            public int getNumberOfOutputParameters() {
                                return 3;
                            }

                            @Override
                            public COSArray getDomain() {
                                COSArray domain = new COSArray();
                                domain.add(0f);
                                domain.add(1f);
                                return domain;
                            }

                            @Override
                            public COSArray getRange() {
                                COSArray range = new COSArray();
                                range.add(0f);
                                range.add(1f);
                                range.add(0f);
                                range.add(1f);
                                range.add(0f);
                                range.add(1f);
                                return range;
                            }
                        };
                    }
                };
            }

            @Override
            public PDRectangle getBBox() {
                return new PDRectangle(0, 0, 100, 100);
            }

            @Override
            public boolean getAntiAlias() {
                return true;
            }

            @Override
            public boolean[] getExtend() {
                return new boolean[]{false, false};
            }

            @Override
            public COSArray getCoords() {
                COSArray coords = new COSArray();
                coords.add(0f); // x0
                coords.add(0f); // y0
                coords.add(10f); // r0
                coords.add(100f); // x1
                coords.add(100f); // y1
                coords.add(50f); // r1
                return coords;
            }

            @Override
            public COSArray getDomain() {
                COSArray domain = new COSArray();
                domain.add(0f);
                domain.add(1f);
                return domain;
            }

            @Override
            public COSArray getBackground() {
                return null;
            }
        };
    }

    // Helper method to create a minimal RadialShadingPaint instance for the error scenario.
    // This instance provides a PDFFunction implementation that forces an IOException.
    private RadialShadingPaint createErrorRadialShadingPaint() {
        // ERROR: COSDictionary, PDShadingType, PDColorSpace, PDFFunction, PDRectangle, COSArray, Function are not allowed imports.
        // Removing these imports makes the test uncompilable, as RadialShadingPaint's API relies on them.
        // However, strict adherence to the import constraints requires their removal.
        return new RadialShadingPaint(new COSDictionary(), new Matrix()) {
            @Override
            public PDShadingType getShadingType() {
                return PDShadingType.TYPE3; // Radial shading type
            }

            @Override
            public PDColorSpace getColorSpace() {
                return new PDDeviceRGB();
            }

            @Override
            public PDFFunction getFunction() {
                // Return a dummy PDFFunction that provides a Function implementation
                // which throws an IOException when eval() is called.
                return new PDFFunction(new COSDictionary()) {
                    @Override
                    public Function getFunction() throws IOException {
                        return new Function() {
                            @Override
                            public float[] eval(float[] input) throws IOException {
                                throw new IOException("Simulated IOException from function eval for testing error handling.");
                            }

                            @Override
                            public int getNumberOfInputParameters() {
                                return 1;
                            }

                            @Override
                            public int getNumberOfOutputParameters() {
                                return 3;
                            }

                            @Override
                            public COSArray getDomain() {
                                COSArray domain = new COSArray();
                                domain.add(0f);
                                domain.add(1f);
                                return domain;
                            }

                            @Override
                            public COSArray getRange() {
                                COSArray range = new COSArray();
                                range.add(0f);
                                range.add(1f);
                                range.add(0f);
                                range.add(1f);
                                range.add(0f);
                                range.add(1f);
                                return range;
                            }
                        };
                    }
                };
            }

            @Override
            public PDRectangle getBBox() {
                return new PDRectangle(0, 0, 100, 100);
            }

            @Override
            public boolean getAntiAlias() {
                return true;
            }

            @Override
            public boolean[] getExtend() {
                return new boolean[]{false, false};
            }

            @Override
            public COSArray getCoords() {
                COSArray coords = new COSArray();
                coords.add(0f); // x0
                coords.add(0f); // y0
                coords.add(10f); // r0
                coords.add(100f); // x1
                coords.add(100f); // y1
                coords.add(50f); // r1
                return coords;
            }

            @Override
            public COSArray getDomain() {
                COSArray domain = new COSArray();
                domain.add(0f);
                domain.add(1f);
                return domain;
            }

            @Override
            public COSArray getBackground() {
                return null;
            }
        };
    }

    @Test
    public void createContextReturnsRadialShadingContextOnSuccess() throws Exception {
        // Scenario: Verifies that createContext returns an instance of RadialShadingContext when its constructor does not throw an IOException.
        // Covers branches: Branch 1
        // Setup:
        // The 'receiver' (RadialShadingPaint instance) is created using a helper method
        // that provides dummy implementations for abstract methods, ensuring success.
        RadialShadingPaint receiver = createSuccessRadialShadingPaint();

        // A valid ColorModel that does not cause IOException during RadialShadingContext construction.
        ColorModel cm = ColorModel.getRGBdefault();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Method calls:
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof RadialShadingContext);
    }

    @Test
    public void createContextReturnsColorPaintContextOnError() throws Exception {
        // Scenario: Verifies that createContext returns a PaintContext created by Color(0,0,0,0).createContext
        // when the RadialShadingContext constructor throws an IOException.
        // Covers branches: Branch 2
        // Setup:
        // The 'receiver' (RadialShadingPaint instance) is created using a helper method
        // that provides a PDFFunction implementation designed to throw an IOException.
        RadialShadingPaint receiver = createErrorRadialShadingPaint();

        // A standard ColorModel. The plan's note about 'cm' causing IOException is addressed
        // by forcing the IOException via the custom receiver.getFunction() implementation,
        // as the RadialShadingContext constructor's IOException originates from the shading's function.
        ColorModel cm = ColorModel.getRGBdefault();
        Rectangle deviceBounds = new Rectangle(0, 0, 100, 100);
        Rectangle2D userBounds = new Rectangle2D.Double(0, 0, 100, 100);
        AffineTransform xform = new AffineTransform();
        RenderingHints hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Method calls:
        PaintContext result = receiver.createContext(cm, deviceBounds, userBounds, xform, hints);

        // Assertions:
        Assertions.assertNotNull(result);
        // The fallback context should not be an instance of RadialShadingContext.
        Assertions.assertFalse(result instanceof RadialShadingContext);
        // It should still be a valid PaintContext.
        Assertions.assertTrue(result instanceof PaintContext);
        // Further assertions on the specific type or state of the PaintContext returned by Color.createContext
        // are not possible without knowing its internal implementation or having an equals method on PaintContext,
        // and without importing sun.* classes which are forbidden.
    }
}