package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.Color;
import java.awt.Paint;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;

public class SampledImageReader_getStencilImage_Test {

    /**
     * Helper method to create a PDImage mock for common cases.
     * This mock implements only the methods expected to be called by getStencilImage
     * and provides minimal or UOE implementations for others to adhere to strict import rules.
     */
    private PDImage createMockPDImage(int width, int height, byte[] inputStreamBytes, float[] decodeArray) {
        return new PDImage() {
            @Override
            public int getWidth() {
                return width;
            }

            @Override
            public int getHeight() {
                return height;
            }

            @Override
            public InputStream createInputStream() throws IOException {
                return new ByteArrayInputStream(inputStreamBytes);
            }

            @Override
            public float[] getDecodeArray() {
                return decodeArray;
            }

            // --- Minimal implementations for other abstract methods ---
            // These methods are not expected to be called by getStencilImage based on the test plan.
            // If they are called, it indicates an issue with the test plan's assumptions or the method under test.
            // We return default values or throw UnsupportedOperationException if types are not in PLANNED IMPORTS.

            @Override
            public String getSuffix() { return null; }
            @Override
            public int getBitsPerComponent() { return 1; } // Stencil images are typically 1-bit
            @Override
            public boolean getInterpolate() { return false; }
            @Override
            public boolean isStencil() { return true; } // Stencil images are always stencil
            @Override
            public PDImage getMask() throws IOException { return null; }
            @Override
            public PDImage getMask(boolean inverted) throws IOException { return null; }
            @Override
            public BufferedImage getImage() throws IOException { return null; }
            @Override
            public void writeTo(java.io.OutputStream out) throws IOException { throw new UnsupportedOperationException("Not implemented for test: writeTo(OutputStream)"); }
            @Override
            public void writeTo(java.io.OutputStream out, PDImage.Format format) throws IOException { throw new UnsupportedOperationException("Not implemented for test: writeTo(OutputStream, Format)"); }

            // Methods requiring types not in PLANNED IMPORTS, thus throwing UOE
            // This is a compromise to adhere to strict import rules.
            @Override
            public org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace getColorSpace() { throw new UnsupportedOperationException("PDColorSpace not in PLANNED IMPORTS"); }
            @Override
            public org.apache.pdfbox.pdmodel.graphics.image.PDSoftMask getSoftMask() { throw new UnsupportedOperationException("PDSoftMask not in PLANNED IMPORTS"); }
            @Override
            public BufferedImage getImage(java.util.List<String> colorSpaces) { throw new UnsupportedOperationException("java.util.List not in PLANNED IMPORTS"); }
            @Override
            public org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject toXObject() { throw new UnsupportedOperationException("PDImageXObject not in PLANNED IMPORTS"); }
        };
    }

    /**
     * Helper method for PDImage mock that throws IOException on createInputStream.
     */
    private PDImage createMockPDImageWithIOException(int width, int height, float[] decodeArray) {
        return new PDImage() {
            @Override
            public int getWidth() {
                return width;
            }

            @Override
            public int getHeight() {
                return height;
            }

            @Override
            public InputStream createInputStream() throws IOException {
                throw new IOException("Simulated IOException for testing");
            }

            @Override
            public float[] getDecodeArray() {
                return decodeArray;
            }

            // --- Minimal implementations for other abstract methods ---
            @Override public String getSuffix() { return null; }
            @Override public int getBitsPerComponent() { return 1; }
            @Override public boolean getInterpolate() { return false; }
            @Override public boolean isStencil() { return true; }
            @Override public PDImage getMask() throws IOException { return null; }
            @Override public PDImage getMask(boolean inverted) throws IOException { return null; }
            @Override public BufferedImage getImage() throws IOException { return null; }
            @Override public void writeTo(java.io.OutputStream out) throws IOException { throw new UnsupportedOperationException("Not implemented for test: writeTo(OutputStream)"); }
            @Override public void writeTo(java.io.OutputStream out, PDImage.Format format) throws IOException { throw new UnsupportedOperationException("Not implemented for test: writeTo(OutputStream, Format)"); }

            // Methods requiring types not in PLANNED IMPORTS
            @Override public org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace getColorSpace() { throw new UnsupportedOperationException("PDColorSpace not in PLANNED IMPORTS"); }
            @Override public org.apache.pdfbox.pdmodel.graphics.image.PDSoftMask getSoftMask() { throw new UnsupportedOperationException("PDSoftMask not in PLANNED IMPORTS"); }
            @Override public BufferedImage getImage(java.util.List<String> colorSpaces) { throw new UnsupportedOperationException("java.util.List not in PLANNED IMPORTS"); }
            @Override public org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject toXObject() { throw new UnsupportedOperationException("PDImageXObject not in PLANNED IMPORTS"); }
        };
    }


    @Test
    public void basicStencilAllTransparent() throws IOException {
        // Scenario: Verifies that an image with all mask bits matching the 'value' (transparent) results in a fully transparent masked image.
        // Covers branches: Branch 1, Branch 3, Branch 6, Branch 7, Branch 9, Branch 11, Branch 13, Branch 16, Branch 18
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0xFF } (all bits are 1)
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(8, 1, new byte[]{(byte) 0xFF}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        // Verify all pixels are transparent (ARGB: 0x00000000)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            for (int y = 0; y < resultImage.getHeight(); y++) {
                Assertions.assertEquals(0x00000000, resultImage.getRGB(x, y));
            }
        }
    }

    @Test
    public void basicStencilAllOpaque() throws IOException {
        // Scenario: Verifies that an image with all mask bits not matching the 'value' (opaque) results in a fully opaque masked image.
        // Covers branches: Branch 1, Branch 3, Branch 6, Branch 7, Branch 9, Branch 11, Branch 14, Branch 16, Branch 18
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0x00 } (all bits are 0)
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(8, 1, new byte[]{(byte) 0x00}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        // Verify all pixels are opaque black (ARGB: 0xFF000000)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            for (int y = 0; y < resultImage.getHeight(); y++) {
                Assertions.assertEquals(0xFF000000, resultImage.getRGB(x, y));
            }
        }
    }

    @Test
    public void inverseStencilAllTransparent() throws IOException {
        // Scenario: Verifies that an inverse stencil image with all mask bits matching the 'value' (transparent) results in a fully transparent masked image.
        // Covers branches: Branch 1, Branch 4, Branch 6, Branch 7, Branch 9, Branch 11, Branch 13, Branch 16, Branch 18
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0x00 } (all bits are 0)
        // getDecodeArray(pdImage) conceptually returns {1f, 0f} (making 'value' = 0)
        PDImage pdImage = createMockPDImage(8, 1, new byte[]{(byte) 0x00}, new float[]{1f, 0f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        // Verify all pixels are transparent (ARGB: 0x00000000)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            for (int y = 0; y < resultImage.getHeight(); y++) {
                Assertions.assertEquals(0x00000000, resultImage.getRGB(x, y));
            }
        }
    }

    @Test
    public void inverseStencilAllOpaque() throws IOException {
        // Scenario: Verifies that an inverse stencil image with all mask bits not matching the 'value' (opaque) results in a fully opaque masked image.
        // Covers branches: Branch 1, Branch 4, Branch 6, Branch 7, Branch 9, Branch 11, Branch 14, Branch 16, Branch 18
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0xFF } (all bits are 1)
        // getDecodeArray(pdImage) conceptually returns {1f, 0f} (making 'value' = 0)
        PDImage pdImage = createMockPDImage(8, 1, new byte[]{(byte) 0xFF}, new float[]{1f, 0f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        // Verify all pixels are opaque black (ARGB: 0xFF000000)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            for (int y = 0; y < resultImage.getHeight(); y++) {
                Assertions.assertEquals(0xFF000000, resultImage.getRGB(x, y));
            }
        }
    }

    @Test
    public void stencilImageWidthNotMultipleOf8() throws IOException {
        // Scenario: Tests an image where the width is not a multiple of 8, ensuring `rowLen` calculation and inner loop `x == width` break work correctly.
        // Covers branches: Branch 1, Branch 3, Branch 5, Branch 7, Branch 9, Branch 11, Branch 14, Branch 15, Branch 18
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 7
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0x00 } (all bits are 0)
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(7, 1, new byte[]{(byte) 0x00}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(7, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        // Verify all pixels are opaque black (ARGB: 0xFF000000)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            for (int y = 0; y < resultImage.getHeight(); y++) {
                Assertions.assertEquals(0xFF000000, resultImage.getRGB(x, y));
            }
        }
    }

    @Test
    public void stencilImageEmptyHeight() throws IOException {
        // Scenario: Tests an image with zero height, ensuring the outer loop does not execute.
        // Covers branches: Branch 1, Branch 3, Branch 6, Branch 8
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 0
        // pdImage.createInputStream() returns an empty ByteArrayInputStream
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(8, 0, new byte[]{}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(0, resultImage.getHeight()); // Expecting 0 height image
    }

    @Test
    public void stencilImageEmptyWidth() throws IOException {
        // Scenario: Tests an image with zero width, ensuring the inner loops do not execute.
        // Covers branches: Branch 1, Branch 3, Branch 6, Branch 7, Branch 10
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 0
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() returns an empty ByteArrayInputStream
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(0, 1, new byte[]{}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(0, resultImage.getWidth()); // Expecting 0 width image
        Assertions.assertEquals(1, resultImage.getHeight());
    }

    @Test
    public void stencilImageThrowsIOException() throws Exception {
        // Scenario: Verifies that an IOException during InputStream creation is caught and rethrown.
        // Covers branches: Branch 2
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 1
        // pdImage.getHeight() returns 1
        // pdImage.createInputStream() throws an IOException
        // getDecodeArray(pdImage) conceptually returns {0f, 1f}
        PDImage pdImage = createMockPDImageWithIOException(1, 1, new float[]{0f, 1f});

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> SampledImageReader.getStencilImage(pdImage, paint));
    }

    @Test
    public void stencilImagePrematureEOF() throws IOException {
        // Scenario: Verifies that a premature EOF during image data reading is handled by logging a warning and breaking the outer loop.
        // Covers branches: Branch 1, Branch 3, Branch 6, Branch 7, Branch 9, Branch 11, Branch 14, Branch 16, Branch 17
        // Setup:
        Paint paint = Color.BLACK;
        // Conceptual PDImage instance:
        // pdImage.getWidth() returns 8
        // pdImage.getHeight() returns 2
        // pdImage.createInputStream() returns a ByteArrayInputStream containing { (byte) 0x00 } (only one byte for two rows)
        // getDecodeArray(pdImage) conceptually returns {0f, 1f} (making 'value' = 1)
        PDImage pdImage = createMockPDImage(8, 2, new byte[]{(byte) 0x00}, new float[]{0f, 1f});

        // Method calls:
        BufferedImage resultImage = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(8, resultImage.getWidth());
        Assertions.assertEquals(2, resultImage.getHeight());
        // Verify first row is opaque black (bits are 0, value is 1, so bit != value, set to opaque)
        for (int x = 0; x < resultImage.getWidth(); x++) {
            Assertions.assertEquals(0xFF000000, resultImage.getRGB(x, 0));
        }
        // Verify second row is transparent (as the loop broke early due to EOF, it wasn't processed,
        // and BufferedImage.TYPE_INT_ARGB initializes pixels to 0x00000000 transparent black).
        for (int x = 0; x < resultImage.getWidth(); x++) {
            Assertions.assertEquals(0x00000000, resultImage.getRGB(x, 1));
        }
    }
}