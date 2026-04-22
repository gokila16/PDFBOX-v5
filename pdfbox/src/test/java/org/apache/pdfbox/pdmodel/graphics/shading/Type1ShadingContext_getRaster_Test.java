package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.PDResources; // Required for PDShadingType1 constructor
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NegativeArraySizeException;

public class Type1ShadingContext_getRaster_Test {

    // MockWritableRaster
    private static class MockWritableRaster extends WritableRaster {
        private int[] pixels; // Stores R, G, B, A components for each pixel

        protected MockWritableRaster(ColorModel cm, int width, int height) {
            super(cm, cm.createCompatibleSampleModel(width, height), new java.awt.Point(0, 0));
            this.width = width;
            this.height = height;
            this.minX = 0;
            this.minY = 0;
            this.numBands = 4; // Assuming ARGB
            this.pixels = new int[width * height * numBands]; // R, G, B, A for each pixel
            // Initialize with 0s as per plan for default values
            for (int i = 0; i < pixels.length; i++) {
                pixels[i] = 0;
            }
        }

        @Override
        public int getWidth() {
            return width;
        }

        @Override
        public int getHeight() {
            return height;
        }

        @Override
        public int[] getPixels(int x, int y, int w, int h, int[] iArray) {
            if (iArray == null) {
                iArray = new int[w * h * numBands];
            }
            int k = 0;
            for (int j = y; j < y + h; j++) {
                for (int i = x; i < x + w; i++) {
                    if (i >= 0 && i < this.width && j >= 0 && j < this.height) {
                        int index = (j * this.width + i) * numBands;
                        iArray[k++] = pixels[index];     // R
                        iArray[k++] = pixels[index + 1]; // G
                        iArray[k++] = pixels[index + 2]; // B
                        iArray[k++] = pixels[index + 3];
// A
                    } else {
                        // If outside raster bounds, return default 0s
                        iArray[k++] = 0;
                        iArray[k++] = 0;
                        iArray[k++] = 0;
                        iArray[k++] = 0;
                    }
                }
            }
            return iArray;
        }

        @Override
        public void setPixels(int x, int y, int w, int h, int[] iArray) {
            int k = 0;
            for (int j = y; j < y + h; j++) {
                for (int i = x; i < x + w; i++) {
                    if (i >= 0 && i < this.width && j >= 0 && j < this.height) {
                        int index = (j * this.width + i) * numBands;
                        pixels[index] = iArray[k++];     // R
                        pixels[index + 1] = iArray[k++]; // G
                        pixels[index + 2] = iArray[k++]; // B
                        pixels[index + 3] = iArray[k++]; // A
                    } else {
                        // Consume array elements even if outside bounds
                        k += numBands;
                    }
                }
            }
        }
    }

    // MockColorModel
    private static class MockColorModel extends ColorModel {
        protected MockColorModel() {
            super(32); // 32-bit ARGB
        }

        @Override
        public WritableRaster createCompatibleWritableRaster(int w, int h) {
            return new MockWritableRaster(this, w, h);
        }

        @Override
        public int getPixelSize() {
            return 32; // ARGB
        }

        @Override
        public int getRGB(Object inData) {
            // inData is expected to be an int[] of size 4 (R, G, B, A)
            if (inData instanceof int[]) {
                int[] components = (int[]) inData;
                if (components.length >= 4) {
                    int r = components[0];
                    int g = components[1];
                    int b = components[2];
                    int a = components[3];
                    return (a << 24) | (r << 16) | (g << 8) | b;
                }
            }
            return 0; // Default or error
        }

        @Override
        public int getAlpha(Object inData) { return 255; }
        @Override
        public int getRed(Object inData) { return 0; }
        @Override
        public int getGreen(Object inData) { return 0; }
        @Override
        public int getBlue(Object inData) { return 0; }
    }

    // MockPDShadingType1
    private static class MockPDShadingType1 extends PDShadingType1 {
        private float[] evalFunctionReturnValue;
        private boolean throwIOExceptionOnEval;
        private boolean evalFunctionCalled; // Track if evalFunction was called

        public MockPDShadingType1() {
            super((PDResources) null); // PDShadingType1 constructor takes PDResources
            this.evalFunctionReturnValue = new float[] {0f, 0f, 0f}; // Default
            this.throwIOExceptionOnEval = false;
            this.evalFunctionCalled = false;
        }

        public void setEvalFunctionReturnValue(float[] value) {
            this.evalFunctionReturnValue = value;
        }

        public void setThrowIOExceptionOnEval(boolean throwException) {
            this.throwIOExceptionOnEval = throwException;
        }

        public boolean wasEvalFunctionCalled() {
            return evalFunctionCalled;
        }

        @Override
        public float[] evalFunction(float[] values) throws IOException {
            this.evalFunctionCalled = true; // Mark as called
            if (throwIOExceptionOnEval) {
                throw new IOException("Test evalFunction error");
            }
            return evalFunctionReturnValue;
        }
    }

    // MockPDColorSpace
    private static class MockPDColorSpace extends PDColorSpace {
        private float[] toRGBReturnValue;
        private boolean throwIOExceptionOnToRGB;
        private float[] lastToRGBInput; // To allow assertion on input values
        private boolean toRGBCalled; // Track if toRGB was called

        public MockPDColorSpace() {
            this.toRGBReturnValue = new float[] {0f, 0f, 0f}; // Default
            this.throwIOExceptionOnToRGB = false;
            this.toRGBCalled = false;
        }

        public void setToRGBReturnValue(float[] value) {
            this.toRGBReturnValue = value;
        }

        public void setThrowIOExceptionOnToRGB(boolean throwException) {
            this.throwIOExceptionOnToRGB = throwException;
        }

        public float[] getLastToRGBInput() {
            return lastToRGBInput;
        }

        public boolean wasToRGBCalled() {
            return toRGBCalled;
        }

        @Override
        public float[] toRGB(float[] value) throws IOException {
            this.toRGBCalled = true; // Mark as called
            if (throwIOExceptionOnToRGB) {
                throw new IOException("Test toRGB error");
            }
            this.lastToRGBInput = value; // Store for assertion
            return toRGBReturnValue;
        }

        @Override
        public String getName() { return "MockColorSpace"; }
        @Override
        public int getNumberOfComponents() { return 3; }
        @Override
        public float[] getDefaultDecode(int bitsPerComponent) { return new float[0]; }
        @Override
        public PDColor getInitialColor() { return null; }
    }

    // MockPDColor
    private static class MockPDColor extends PDColor {
        private float[] components;

        public MockPDColor(float[] components) {
            super(components, (PDColorSpace) null); // PDColor constructor takes float[] components, PDColorSpace cs
            this.components = components;
        }

        @Override
        public float[] getComponents() {
            return components;
        }
    }

    // TestType1ShadingContext - the concrete subclass for testing
    private static class TestType1ShadingContext extends Type1ShadingContext {
        private MockPDColor mockBackground;
        private MockPDColorSpace mockColorSpace;

        public TestType1ShadingContext(
                PDShadingType1 shadingType,
                ColorModel cm,
                AffineTransform xform,
                float[] domain,
                MockPDColor background, // Use MockPDColor here
                MockPDColorSpace cs) throws IOException {
            super(shadingType, cm, xform, domain, background, cs);
            this.mockBackground = background;
            this.mockColorSpace = cs;
        }

        @Override
        public float[] getBackground() {
            return mockBackground != null ? mockBackground.getComponents() : null;
        }

        @Override
        public PDColorSpace getShadingColorSpace() {
            return mockColorSpace;
        }
    }

    @Test
    public void getRaster_zeroWidthAndHeight_returnsEmptyRaster() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        MockColorModel mockColorModel = new MockColorModel();
        AffineTransform rat = new AffineTransform(); // Identity
        float[] domain = new float[] {0f, 1f, 0f, 1f};
        MockPDColor mockBackground = (MockPDColor) null;
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null;

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 0;
        int h = 0;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertEquals(0, raster.getWidth());
        Assertions.assertEquals(0, raster.getHeight());
    }

    @Test
    public void getRaster_negativeWidth_throwsNegativeArraySizeException() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        MockColorModel mockColorModel = new MockColorModel();
        AffineTransform rat = new AffineTransform();
        float[] domain = new float[] {0f, 1f, 0f, 1f};
        MockPDColor mockBackground = (MockPDColor) null;
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null;

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = -1;
        int h = 1;

        // Method calls & Assertions
        Assertions.assertThrows(NegativeArraySizeException.class, () -> receiver.getRaster(x, y, w, h));
    }

    @Test
    public void getRaster_happyPath_pointInsideDomain_noColorSpace() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        mockShadingType.setEvalFunctionReturnValue(new float[] {0.5f, 0.6f, 0.7f});

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {0f, 100f, 0f, 100f}; // (0,0) is inside
        MockPDColor mockBackground = (MockPDColor) null;
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null; // No color space conversion

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertTrue(mockShadingType.wasEvalFunctionCalled());
        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals((int)(0.5f * 255), pixelData[0]); // R
        Assertions.assertEquals((int)(0.6f * 255), pixelData[1]); // G
        Assertions.assertEquals((int)(0.7f * 255), pixelData[2]); // B
        Assertions.assertEquals(255, pixelData[3]); // A
    }

    @Test
    public void getRaster_happyPath_pointInsideDomain_withColorSpace() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        mockShadingType.setEvalFunctionReturnValue(new float[] {0.5f, 0.6f, 0.7f});

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {0f, 100f, 0f, 100f}; // (0,0) is inside
        MockPDColor mockBackground = (MockPDColor) null;

        MockPDColorSpace mockColorSpace = new MockPDColorSpace();
        mockColorSpace.setToRGBReturnValue(new float[] {0.8f, 0.9f, 1.0f});

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertTrue(mockShadingType.wasEvalFunctionCalled());
        Assertions.assertTrue(mockColorSpace.wasToRGBCalled());
        Assertions.assertArrayEquals(new float[] {0.5f, 0.6f, 0.7f}, mockColorSpace.getLastToRGBInput(), 0.001f);

        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals((int)(0.8f * 255), pixelData[0]); // R
        Assertions.assertEquals((int)(0.9f * 255), pixelData[1]); // G
        Assertions.assertEquals((int)(1.0f * 255), pixelData[2]); // B
        Assertions.assertEquals(255, pixelData[3]); // A
    }

    @Test
    public void getRaster_pointOutsideDomain_backgroundIsNull_continues() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        // evalFunction should not be called
        mockShadingType.setEvalFunctionReturnValue(new float[] {0f, 0f, 0f}); // Set a default, but expect not called

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {10f, 20f, 10f, 20f}; // (0,0) is outside
        MockPDColor mockBackground = (MockPDColor) null;
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null;

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertFalse(mockShadingType.wasEvalFunctionCalled()); // evalFunction should NOT be called
        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals(0, pixelData[0]); // R (default value from MockWritableRaster)
        Assertions.assertEquals(0, pixelData[1]); // G (default value)
        Assertions.assertEquals(0, pixelData[2]); // B (default value)
        Assertions.assertEquals(0, pixelData[3]); // A (default value)
    }

    @Test
    public void getRaster_pointOutsideDomain_backgroundIsNotNull_usesBackground() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        // evalFunction should not be called
        mockShadingType.setEvalFunctionReturnValue(new float[] {0f, 0f, 0f}); // Set a default, but expect not called

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {10f, 20f, 10f, 20f}; // (0,0) is outside
        MockPDColor mockBackground = new MockPDColor(new float[] {0.1f, 0.2f, 0.3f});
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null; // No color space conversion

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertFalse(mockShadingType.wasEvalFunctionCalled()); // evalFunction should NOT be called
        Assertions.assertFalse(mockColorSpace.wasToRGBCalled()); // toRGB should NOT be called
        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals((int)(0.1f * 255), pixelData[0]); // R
        Assertions.assertEquals((int)(0.2f * 255), pixelData[1]); // G
        Assertions.assertEquals((int)(0.3f * 255), pixelData[2]); // B
        Assertions.assertEquals(255, pixelData[3]); // A
    }

    @Test
    public void getRaster_evalFunctionThrowsIOException_continues() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        mockShadingType.setThrowIOExceptionOnEval(true); // evalFunction throws IOException

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {0f, 100f, 0f, 100f}; // (0,0) is inside
        MockPDColor mockBackground = (MockPDColor) null;
        MockPDColorSpace mockColorSpace = (MockPDColorSpace) null;

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertTrue(mockShadingType.wasEvalFunctionCalled()); // evalFunction was called and threw
        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null
);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals(0, pixelData[0]); // R (default value from MockWritableRaster)
        Assertions.assertEquals(0, pixelData[1]); // G (default value)
        Assertions.assertEquals(0, pixelData[2]); // B (default value)
        Assertions.assertEquals(0, pixelData[3]); // A (default value)
    }

    @Test
    public void getRaster_toRGBThrowsIOException_continues() throws IOException {
        // Setup
        MockPDShadingType1 mockShadingType = new MockPDShadingType1();
        mockShadingType.setEvalFunctionReturnValue(new float[] {0.5f, 0.6f, 0.7f});

        MockColorModel mockColorModel = new MockColorModel();

        AffineTransform rat = new AffineTransform(); // Identity transformation
        float[] domain = new float[] {0f, 100f, 0f, 100f}; // (0,0) is inside
        MockPDColor mockBackground = (MockPDColor) null;

        MockPDColorSpace mockColorSpace = new MockPDColorSpace();
        mockColorSpace.setThrowIOExceptionOnToRGB(true); // toRGB throws IOException

        TestType1ShadingContext receiver = new TestType1ShadingContext(
                mockShadingType, mockColorModel, rat, domain, mockBackground, mockColorSpace);

        int x = 0;
        int y = 0;
        int w = 1;
        int h = 1;

        // Method calls
        Raster raster = receiver.getRaster(x, y, w, h);

        // Assertions
        Assertions.assertNotNull(raster);
        Assertions.assertTrue(mockShadingType.wasEvalFunctionCalled());
        Assertions.assertTrue(mockColorSpace.wasToRGBCalled()); // toRGB was called and threw
        int[] pixelData = raster.getPixels(0, 0, 1, 1, (int[]) null);
        Assertions.assertEquals(4, pixelData.length);
        Assertions.assertEquals(0, pixelData[0]); // R (default value from MockWritableRaster)
        Assertions.assertEquals(0, pixelData[1]); // G (default value)
        Assertions.assertEquals(0, pixelData[2]); // B (default value)
        Assertions.assertEquals(0, pixelData[3]); // A (default value)
    }
}