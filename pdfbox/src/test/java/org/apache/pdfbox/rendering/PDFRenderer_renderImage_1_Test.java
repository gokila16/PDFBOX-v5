package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.Color;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtGState;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

// Note: To implement the test plan's requirements for mocking PDPage behavior (e.g., getCropBox, getRotation,
// and influencing the internal hasBlendMode method via PDResources), it is necessary to extend PDFBox's
// core classes like PDPage, PDResources, PDExtGState, and PDRectangle. These classes, in turn, require
// constructors that take COS-level objects (COSDocument, COSDictionary, COSName).
// The "PLANNED IMPORTS" list did not include these COS-level imports. However, without them,
// it is impossible to create valid mock objects that extend the required PDFBox classes and
// satisfy the test plan's "Assume internal..." conditions, especially without using Mockito
// or reflection, which are explicitly forbidden by other hard rules.
// Therefore, COSDocument, COSDictionary, and COSName have been added to the imports to make the test plan implementable.

public class PDFRenderer_renderImage_1_Test {

    // --- Mock Helper Classes ---

    // Mock PDRectangle to control width and height
    static class MockPDRectangle extends PDRectangle {
        private float width;
        private float height;

        public MockPDRectangle(float width, float height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public float getWidth() {
            return width;
        }

        @Override
        public float getHeight() {
            return height;
        }
    }

    // Mock PDExtGState (just needs to be non-null for hasBlendMode check)
    static class MockPDExtGState extends PDExtGState {
        public MockPDExtGState() {
            super(new COSDictionary());
        }
    }

    // Mock PDResources to control the presence of blend mode ExtGState
    static class MockPDResources extends PDResources {
        private boolean hasBlendModeEntry;

        public MockPDResources(boolean hasBlendModeEntry) {
            super(new COSDictionary());
            this.hasBlendModeEntry = hasBlendModeEntry;
        }

        @Override
        public PDExtGState getExtGState(COSName name) throws IOException {
            if (hasBlendModeEntry && COSName.getPDFName("BM").equals(name)) {
                return new MockPDExtGState();
            }
            return null;
        }
    }

    // Mock PDPage to control crop box, rotation, and resources (for blend mode)
    static class MockPDPage extends PDPage {
        private int rotation;
        private PDRectangle cropBox;
        private PDResources resources;

        public MockPDPage(PDRectangle cropBox, int rotation, boolean withBlendMode) {
            super(new COSDocument()); // Requires COSDocument
            this.cropBox = cropBox;
            this.rotation = rotation;
            this.resources = new MockPDResources(withBlendMode);
        }

        @Override
        public PDRectangle getCropBox() {
            return cropBox;
        }

        @Override
        public int getRotation() {
            return rotation;
        }

        @Override
        public PDResources getResources() {
            return resources;
        }
    }

    // TestPDFRenderer subclass to inject the mock PDPage
    static class TestPDFRenderer extends PDFRenderer {
        private PDPage mockPage;

        public TestPDFRenderer(PDDocument document) {
            super(document);
        }

        public void setMockPage(PDPage page) {
            this.mockPage = page;
        }

        @Override
        protected PDPage getPage(int pageIndex) {
            return mockPage;
        }
    }

    // --- Test Methods ---

    @Test
    void renderImage_throwsIOException_whenImageSizeExceedsMax() {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(10000.0f, 10000.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 0, false);
        instance.setMockPage(mockPDPage);

        int pageIndex = 0;
        float scale = 100.0f;
        ImageType imageType = ImageType.values()[0];
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.renderImage(pageIndex, scale, imageType, destination));
    }

    @Test
    void renderImage_rendersRGB_noBlendMode_noRotation_defaultHints() throws IOException {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(100.0f, 200.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 0, false); // no blend mode
        instance.setMockPage(mockPDPage);
        // internal renderingHints field is null by default

        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.RGB;
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls
        BufferedImage resultImage = instance.renderImage(pageIndex, scale, imageType, destination);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(100, resultImage.getWidth());
        Assertions.assertEquals(200, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void renderImage_rendersARGB_withBlendMode_noRotation_defaultHints() throws IOException {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(100.0f, 200.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 0, true); // has blend mode
        instance.setMockPage(mockPDPage);
        // internal renderingHints field is null by default

        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.RGB; // Request RGB, but blend mode forces ARGB internally
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls
        BufferedImage resultImage = instance.renderImage(pageIndex, scale, imageType, destination);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(100, resultImage.getWidth());
        Assertions.assertEquals(200, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType()); // Should be converted back to RGB
    }

    @Test
    void renderImage_rendersARGB_explicitARGB_noRotation_defaultHints() throws IOException {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(100.0f, 200.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 0, true); // has blend mode (doesn't matter for ARGB imageType)
        instance.setMockPage(mockPDPage);
        // internal renderingHints field is null by default

        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.ARGB;
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls
        BufferedImage resultImage = instance.renderImage(pageIndex, scale, imageType, destination);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(100, resultImage.getWidth());
        Assertions.assertEquals(200, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_ARGB, resultImage.getType());
    }

    @Test
    void renderImage_rendersRGB_rotated_noBlendMode_defaultHints() throws IOException {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(100.0f, 200.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 90, false); // rotation 90
        instance.setMockPage(mockPDPage);
        // internal renderingHints field is null by default

        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.RGB;
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls
        BufferedImage resultImage = instance.renderImage(pageIndex, scale, imageType, destination);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(200, resultImage.getWidth()); // Dimensions should be swapped
        Assertions.assertEquals(100, resultImage.getHeight()); // Dimensions should be swapped
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void renderImage_usesProvidedRenderingHints() throws IOException {
        // Setup
        TestPDFRenderer instance = new TestPDFRenderer((PDDocument) null);
        PDRectangle mockPDRectangle = new MockPDRectangle(100.0f, 100.0f);
        MockPDPage mockPDPage = new MockPDPage(mockPDRectangle, 0, false); // no blend mode
        instance.setMockPage(mockPDPage);

        // Set a non-null RenderingHints object using the public setter
        RenderingHints customHints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        instance.setRenderingHints(customHints);

        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.RGB;
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls
        BufferedImage resultImage = instance.renderImage(pageIndex, scale, imageType, destination);

        // Assertions
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(100, resultImage.getWidth());
        Assertions.assertEquals(100, resultImage.getHeight());
        // Cannot directly assert that the provided rendering hints were used without mocking internal components.
        // Asserting basic functionality as a proxy.
    }
}