package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.rendering.PageDrawer;
import org.apache.pdfbox.rendering.PageDrawerParameters;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.RenderDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDFRenderer_renderPageToGraphics_1_Test {

    // Helper for Graphics2D no-op implementation to avoid repetition
    private Graphics2D createNoOpGraphics2D() {
        return new Graphics2D() {
            @Override public void draw(java.awt.Shape s) {} @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public void drawRenderedImage(java.awt.image.RenderedImage img, java.awt.geom.AffineTransform xform) {} @Override public void drawRenderableImage(java.awt.image.RenderableImage img, java.awt.geom.AffineTransform xform) {} @Override public void dispose() {} @Override public void fill(java.awt.Shape s) {} @Override public java.awt.Color getBackground() { return null; } @Override public java.awt.Shape getClip() { return null; } @Override public java.awt.Rectangle getClipBounds() { return null; } @Override public java.awt.Composite getComposite() { return null; } @Override public java.awt.GraphicsConfiguration getDeviceConfiguration() { return null; } @Override public java.awt.Font getFont() { return null; } @Override public java.awt.FontMetrics getFontMetrics(java.awt.Font f) { return null; } @Override public java.awt.Paint getPaint() { return null; } @Override public java.awt.RenderingHints getRenderingHints() { return null; } @Override public java.awt.Stroke getStroke() { return null; } @Override public java.awt.geom.AffineTransform getTransform() { return null; } @Override public void rotate(double theta) {} @Override public void rotate(double theta, double x, double y) {} @Override public void scale(double sx, double sy) {} @Override public void setBackground(java.awt.Color c) {} @Override public void setClip(java.awt.Shape clip) {} @Override public void setClip(int x, int y, int width, int height) {} @Override public void setComposite(java.awt.Composite comp) {} @Override public void setFont(java.awt.Font font) {} @Override public void setPaint(java.awt.Paint paint) {} @Override public void setRenderingHint(java.awt.RenderingHints.Key hintKey, Object hintValue) {} @Override public void setStroke(java.awt.Stroke s) {} @Override public void setTransform(java.awt.geom.AffineTransform Tx) {} @Override public void shear(double shx, double shy) {} @Override public void transform(java.awt.geom.AffineTransform Tx) {} @Override public void translate(double tx, double ty) {} @Override public void translate(int x, int y) {} @Override public void drawString(String str, int x, int y) {} @Override public void drawString(String str, float x, float y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, int x, int y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, float x, float y) {} @Override public void drawGlyphVector(java.awt.font.GlyphVector g, float x, float y) {} @Override public void fillRect(int x, int y, int width, int height) {} @Override public java.awt.Graphics create() { return null; } @Override public java.awt.Color getColor() { return null; } @Override public void setColor(java.awt.Color c) {} @Override public void setPaintMode() {} @Override public void setXORMode(java.awt.Color c1) {} @Override public java.awt.FontMetrics getFontMetrics() { return null; } @Override public void copyArea(int x, int y, int width, int height, int dx, int dy) {}
        };
    }

    @Test
    public void shouldRenderPageSuccessfullyWhenRenderingHintsAreNull() throws IOException {
        // Setup:
        PDPageTree mockPageTree = new PDPageTree() {
            private List<PDPage> pages = new ArrayList<>();
            public void addPage(PDPage page) { pages.add(page); }
            @Override public PDPage get(int index) { return pages.get(index); }
        };
        PDDocument mockDocument = new PDDocument() {
            @Override public PDPageTree getPages() { return mockPageTree; }
        };
        PDPage mockPage = new PDPage() {
            private PDRectangle cropBox;
            private int rotation;
            public void setCropBox(PDRectangle cropBox) { this.cropBox = cropBox; }
            public void setRotation(int rotation) { this.rotation = rotation; }
            @Override public PDRectangle getCropBox() { return cropBox; }
            @Override public int getRotation() { return rotation; }
        };
        // Store expected width and height to avoid calling hallucinated methods in assertions
        final float expectedWidth = 100.0f;
        final float expectedHeight = 200.0f;
        PDRectangle mockCropBox = new PDRectangle() {
            // These methods are called by the SUT, so they must be implemented in the mock
            @Override public float getWidth() { return expectedWidth; }
            @Override public float getHeight() { return expectedHeight; }
        };
        Graphics2D mockGraphics = new Graphics2D() {
            public boolean clearRectCalled = false;
            public int clearRectX, clearRectY, clearRectWidth, clearRectHeight;
            public RenderingHints renderingHintsSet = null;
            @Override public void clearRect(int x, int y, int width, int height) { clearRectCalled = true; clearRectX = x; clearRectY = y; clearRectWidth = width; clearRectHeight = height; }
            @Override public void setRenderingHints(RenderingHints rh) { this.renderingHintsSet = rh; }
            // Implement other abstract methods as no-ops
            @Override public void draw(java.awt.Shape s) {} @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public void drawRenderedImage(java.awt.image.RenderedImage img, java.awt.geom.AffineTransform xform) {} @Override public void drawRenderableImage(java.awt.image.RenderableImage img, java.awt.geom.AffineTransform xform) {} @Override public void dispose() {} @Override public void fill(java.awt.Shape s) {} @Override public java.awt.Color getBackground() { return null; } @Override public java.awt.Shape getClip() { return null; } @Override public java.awt.Rectangle getClipBounds() { return null; } @Override public java.awt.Composite getComposite() { return null; } @Override public java.awt.GraphicsConfiguration getDeviceConfiguration() { return null; } @Override public java.awt.Font getFont() { return null; } @Override public java.awt.FontMetrics getFontMetrics(java.awt.Font f) { return null; } @Override public java.awt.Paint getPaint() { return null; } @Override public java.awt.RenderingHints getRenderingHints() { return null; } @Override public java.awt.Stroke getStroke() { return null; } @Override public java.awt.geom.AffineTransform getTransform() { return null; } @Override public void rotate(double theta) {} @Override public void rotate(double theta, double x, double y) {} @Override public void scale(double sx, double sy) {} @Override public void setBackground(java.awt.Color c) {} @Override public void setClip(java.awt.Shape clip) {} @Override public void setClip(int x, int y, int width, int height) {} @Override public void setComposite(java.awt.Composite comp) {} @Override public void setFont(java.awt.Font font) {} @Override public void setPaint(java.awt.Paint paint) {} @Override public void setRenderingHint(java.awt.RenderingHints.Key hintKey, Object hintValue) {} @Override public void setStroke(java.awt.Stroke s) {} @Override public void setTransform(java.awt.geom.AffineTransform Tx) {} @Override public void shear(double shx, double shy) {} @Override public void transform(java.awt.geom.AffineTransform Tx) {} @Override public void translate(double tx, double ty) {} @Override public void translate(int x, int y) {} @Override public void drawString(String str, int x, int y) {} @Override public void drawString(String str, float x, float y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, int x, int y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, float x, float y) {} @Override public void drawGlyphVector(java.awt.font.GlyphVector g, float x, float y) {} @Override public void fillRect(int x, int y, int width, int height) {} @Override public java.awt.Graphics create() { return null; } @Override public java.awt.Color getColor() { return null; } @Override public void setColor(java.awt.Color c) {} @Override public void setPaintMode() {} @Override public void setXORMode(java.awt.Color c1) {} @Override public java.awt.FontMetrics getFontMetrics() { return null; } @Override public void copyArea(int x, int y, int width, int height, int dx, int dy) {}
        };
        PageDrawer mockPageDrawer = new PageDrawer(null) {
            public boolean drawPageCalled = false;
            @Override public void drawPage(Graphics2D g, PDRectangle pageSize) throws IOException { drawPageCalled = true; }
        };
        PDFRenderer instance = new PDFRenderer(mockDocument) {
            private PageDrawer internalMockPageDrawer;
            public void setMockPageDrawer(PageDrawer drawer) { this.internalMockPageDrawer = drawer; }
            @Override protected PageDrawer createPageDrawer(PageDrawerParameters parameters) throws IOException { return internalMockPageDrawer; }
        };
        // Link mocks
        mockDocument.getPages().addPage(mockPage);
        mockPage.setCropBox(mockCropBox);
        instance.setMockPageDrawer(mockPageDrawer);
        instance.setRenderingHints(null); // Ensure renderingHints is null

        // Method calls:
        int pageIndex = 0;
        Graphics2D graphics = mockGraphics;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        RenderDestination destination = RenderDestination.VIEW;
        instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination);

        // Assertions:
        Assertions.assertTrue(mockGraphics.clearRectCalled, "clearRect should have been called");
        Assertions.assertEquals(0, mockGraphics.clearRectX);
        Assertions.assertEquals(0, mockGraphics.clearRectY);
        Assertions.assertEquals((int) expectedWidth, mockGraphics.clearRectWidth); // Use expectedWidth
        Assertions.assertEquals((int) expectedHeight, mockGraphics.clearRectHeight); // Use expectedHeight
        Assertions.assertNotNull(mockGraphics.renderingHintsSet, "Default rendering hints should have been created and set");
        Assertions.assertTrue(mockPageDrawer.drawPageCalled, "drawPage should have been called on the PageDrawer");
    }

    @Test
    public void shouldRenderPageSuccessfullyWhenRenderingHintsAreNotNull() throws IOException {
        // Setup:
        PDPageTree mockPageTree = new PDPageTree() {
            private List<PDPage> pages = new ArrayList<>();
            public void addPage(PDPage page) { pages.add(page); }
            @Override public PDPage get(int index) { return pages.get(index); }
        };
        PDDocument mockDocument = new PDDocument() {
            @Override public PDPageTree getPages() { return mockPageTree; }
        };
        PDPage mockPage = new PDPage() {
            private PDRectangle cropBox;
            private int rotation;
            public void setCropBox(PDRectangle cropBox) { this.cropBox = cropBox; }
            public void setRotation(int rotation) { this.rotation = rotation; }
            @Override public PDRectangle getCropBox() { return cropBox; }
            @Override public int getRotation() { return rotation; }
        };
        // Store expected width and height to avoid calling hallucinated methods in assertions
        final float expectedWidth = 100.0f;
        final float expectedHeight = 200.0f;
        PDRectangle mockCropBox = new PDRectangle() {
            // These methods are called by the SUT, so they must be implemented in the mock
            @Override public float getWidth() { return expectedWidth; }
            @Override public float getHeight() { return expectedHeight; }
        };
        Graphics2D mockGraphics = new Graphics2D() {
            public boolean clearRectCalled = false;
            public int clearRectX, clearRectY, clearRectWidth, clearRectHeight;
            public RenderingHints renderingHintsSet = null;
            @Override public void clearRect(int x, int y, int width, int height) { clearRectCalled = true; clearRectX = x; clearRectY = y; clearRectWidth = width; clearRectHeight = height; }
            @Override public void setRenderingHints(RenderingHints rh) { this.renderingHintsSet = rh; }
            // Implement other abstract methods as no-ops (same as above)
            @Override public void draw(java.awt.Shape s) {} @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int x, int y, int width, int height, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.image.ImageObserver observer) { return false; } @Override public boolean drawImage(java.awt.Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, java.awt.Color bgcolor, java.awt.image.ImageObserver observer) { return false; } @Override public void drawRenderedImage(java.awt.image.RenderedImage img, java.awt.geom.AffineTransform xform) {} @Override public void drawRenderableImage(java.awt.image.RenderableImage img, java.awt.geom.AffineTransform xform) {} @Override public void dispose() {} @Override public void fill(java.awt.Shape s) {} @Override public java.awt.Color getBackground() { return null; } @Override public java.awt.Shape getClip() { return null; } @Override public java.awt.Rectangle getClipBounds() { return null; } @Override public java.awt.Composite getComposite() { return null; } @Override public java.awt.GraphicsConfiguration getDeviceConfiguration() { return null; } @Override public java.awt.Font getFont() { return null; } @Override public java.awt.FontMetrics getFontMetrics(java.awt.Font f) { return null; } @Override public java.awt.Paint getPaint() { return null; } @Override public java.awt.RenderingHints getRenderingHints() { return null; } @Override public java.awt.Stroke getStroke() { return null; } @Override public java.awt.geom.AffineTransform getTransform() { return null; } @Override public void rotate(double theta) {} @Override public void rotate(double theta, double x, double y) {} @Override public void scale(double sx, double sy) {} @Override public void setBackground(java.awt.Color c) {} @Override public void setClip(java.awt.Shape clip) {} @Override public void setClip(int x, int y, int width, int height) {} @Override public void setComposite(java.awt.Composite comp) {} @Override public void setFont(java.awt.Font font) {} @Override public void setPaint(java.awt.Paint paint) {} @Override public void setRenderingHint(java.awt.RenderingHints.Key hintKey, Object hintValue) {} @Override public void setStroke(java.awt.Stroke s) {} @Override public void setTransform(java.awt.geom.AffineTransform Tx) {} @Override public void shear(double shx, double shy) {} @Override public void transform(java.awt.geom.AffineTransform Tx) {} @Override public void translate(double tx, double ty) {} @Override public void translate(int x, int y) {} @Override public void drawString(String str, int x, int y) {} @Override public void drawString(String str, float x, float y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, int x, int y) {} @Override public void drawString(java.text.AttributedCharacterIterator iterator, float x, float y) {} @Override public void drawGlyphVector(java.awt.font.GlyphVector g, float x, float y) {} @Override public void fillRect(int x, int y, int width, int height) {} @Override public java.awt.Graphics create() { return null; } @Override public java.awt.Color getColor() { return null; } @Override public void setColor(java.awt.Color c) {} @Override public void setPaintMode() {} @Override public void setXORMode(java.awt.Color c1) {} @Override public java.awt.FontMetrics getFontMetrics() { return null; } @Override public void copyArea(int x, int y, int width, int height, int dx, int dy) {}
        };
        PageDrawer mockPageDrawer = new PageDrawer(null) {
            public boolean drawPageCalled = false;
            @Override public void drawPage(Graphics2D g, PDRectangle pageSize) throws IOException { drawPageCalled = true; }
        };
        RenderingHints customRenderingHints = new RenderingHints(null); // A non-null RenderingHints object
        PDFRenderer instance = new PDFRenderer(mockDocument) {
            private PageDrawer internalMockPageDrawer;
            public void setMockPageDrawer(PageDrawer drawer) { this.internalMockPageDrawer = drawer; }
            @Override protected PageDrawer createPageDrawer(PageDrawerParameters parameters) throws IOException { return internalMockPageDrawer; }
        };
        // Link mocks
        mockDocument.getPages().addPage(mockPage);
        mockPage.setCropBox(mockCropBox);
        instance.setMockPageDrawer(mockPageDrawer);
        instance.setRenderingHints(customRenderingHints); // Set renderingHints to a non-null value

        // Method calls:
        int pageIndex = 0;
        Graphics2D graphics = mockGraphics;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        RenderDestination destination = RenderDestination.VIEW;
        instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination);

        // Assertions:
        Assertions.assertTrue(mockGraphics.clearRectCalled, "clearRect should have been called");
        Assertions.assertEquals((int) expectedWidth, mockGraphics.clearRectWidth); // Use expectedWidth
        Assertions.assertEquals((int) expectedHeight, mockGraphics.clearRectHeight); // Use expectedHeight
        Assertions.assertSame(customRenderingHints, mockGraphics.renderingHintsSet, "Provided rendering hints should have been used");
        Assertions.assertTrue(mockPageDrawer.drawPageCalled, "drawPage should have been called on the PageDrawer");
    }

    @Test
    public void throwsIndexOutOfBoundsExceptionWhenPageIndexIsNegative() {
        // Setup:
        PDPageTree mockPageTree = new PDPageTree() {
            private List<PDPage> pages = new ArrayList<>();
            public void addPage(PDPage page) { pages.add(page); }
            @Override public PDPage get(int index) { throw new IndexOutOfBoundsException("Negative index"); }
        };
        PDDocument mockDocument = new PDDocument() {
            @Override public PDPageTree getPages() { return mockPageTree; }
        };
        Graphics2D mockGraphics = createNoOpGraphics2D();
        // PDFRenderer's pageTree field is initialized from document.getPages()
        PDFRenderer instance = new PDFRenderer(mockDocument);

        // Method calls:
        int pageIndex = -1; // Invalid page index
        Graphics2D graphics = mockGraphics;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        RenderDestination destination = RenderDestination.VIEW;
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }

    @Test
    public void throwsIndexOutOfBoundsExceptionWhenPageIndexIsOutOfBounds() {
        // Setup:
        PDPageTree mockPageTree = new PDPageTree() {
            private List<PDPage> pages = new ArrayList<>();
            public void addPage(PDPage page) { pages.add(page); }
            @Override public PDPage get(int index) {
                if (index >= pages.size()) throw new IndexOutOfBoundsException("Index out of bounds");
                return pages.get(index);
            }
        };
        PDDocument mockDocument = new PDDocument() {
            @Override public PDPageTree getPages() { return mockPageTree; }
        };
        PDPage mockPage = new PDPage(); // Add one page to make size 1
        Graphics2D mockGraphics = createNoOpGraphics2D();
        // PDFRenderer's pageTree field is initialized from document.getPages()
        PDFRenderer instance = new PDFRenderer(mockDocument);
        // Link mocks
        mockDocument.getPages().addPage(mockPage); // Add one page, so valid indices are 0.

        // Method calls:
        int pageIndex = 1; // Invalid page index for a document with 1 page (index 0)
        Graphics2D graphics = mockGraphics;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        RenderDestination destination = RenderDestination.VIEW;
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }

    @Test
    public void throwsIOExceptionWhenPageDrawerDrawPageFails() {
        // Setup:
        PDPageTree mockPageTree = new PDPageTree() {
            private List<PDPage> pages = new ArrayList<>();
            public void addPage(PDPage page) { pages.add(page); }
            @Override public PDPage get(int index) { return pages.get(index); }
        };
        PDDocument mockDocument = new PDDocument() {
            @Override public PDPageTree getPages() { return mockPageTree; }
        };
        PDPage mockPage = new PDPage() {
            private PDRectangle cropBox;
            private int rotation;
            public void setCropBox(PDRectangle cropBox) { this.cropBox = cropBox; }
            public void setRotation(int rotation) { this.rotation = rotation; }
            @Override public PDRectangle getCropBox() { return cropBox; }
            @Override public int getRotation() { return rotation; }
        };
        // Store expected width and height to avoid calling hallucinated methods in assertions
        final float expectedWidth = 100.0f;
        final float expectedHeight = 200.0f;
        PDRectangle mockCropBox = new PDRectangle() {
            // These methods are called by the SUT, so they must be implemented in the mock
            @Override public float getWidth() { return expectedWidth; }
            @Override public float getHeight() { return expectedHeight; }
        };
        Graphics2D mockGraphics = createNoOpGraphics2D();
        PageDrawer mockPageDrawer = new PageDrawer(null) {
            @Override public void drawPage(Graphics2D g, PDRectangle pageSize) throws IOException { throw new IOException("Test IOException from PageDrawer"); }
        };
        PDFRenderer instance = new PDFRenderer(mockDocument) {
            private PageDrawer internalMockPageDrawer;
            public void setMockPageDrawer(PageDrawer drawer) { this.internalMockPageDrawer = drawer; }
            @Override protected PageDrawer createPageDrawer(PageDrawerParameters parameters) throws IOException { return internalMockPageDrawer; }
        };
        // Link mocks
        mockDocument.getPages().addPage(mockPage);
        mockPage.setCropBox(mockCropBox);
        instance.setMockPageDrawer(mockPageDrawer);
        instance.setRenderingHints(null); // Can be null or not null, doesn't affect this branch

        // Method calls:
        int pageIndex = 0;
        Graphics2D graphics = mockGraphics;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        RenderDestination destination = RenderDestination.VIEW;
        Assertions.assertThrows(IOException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }
}