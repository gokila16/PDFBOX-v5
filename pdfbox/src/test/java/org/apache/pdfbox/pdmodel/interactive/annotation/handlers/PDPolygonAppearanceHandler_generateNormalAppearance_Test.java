package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderEffectDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.PDStream;
import org.apache.pdfbox.pdmodel.PDContentStream;


public class PDPolygonAppearanceHandler_generateNormalAppearance_Test {

    // Mock classes (no Mockito allowed)

    static class MockPDAnnotationPolygon extends PDAnnotationPolygon {
        PDRectangle rectangle;
        PDColor interiorColor;
        float constantOpacity;
        PDBorderStyleDictionary borderStyle;
        COSArray border;
        PDBorderEffectDictionary borderEffect;
        PDAppearanceStream normalAppearanceStream;
        boolean setRectangleCalled = false;

        public MockPDAnnotationPolygon() {
            // Call super constructor with dummy values if needed, or ensure it's not used.
            // PDAnnotationPolygon has a constructor PDAnnotationPolygon(COSArray array)
            // For mocking, we can just extend and override.
            super(); // Default constructor exists
        }

        @Override
        public PDRectangle getRectangle() {
            return rectangle;
        }

        @Override
        public void setRectangle(PDRectangle rect) {
            this.rectangle = rect; // Update internal state if needed
            setRectangleCalled = true;
        }

        @Override
        public PDColor getInteriorColor() {
            return interiorColor;
        }

        @Override
        public float getConstantOpacity() {
            
constantOpacity;
        }

        @Override
        public PDBorderStyleDictionary getBorderStyle() {
            return borderStyle;
        }

        @Override
        public COSArray getBorder() {
            return border;
        }

        @Override
        public PDBorderEffectDictionary getBorderEffect() {
            return borderEffect;
        }

        @Override
        public PDAppearanceStream getNormalAppearanceStream() {
            return normalAppearanceStream;
        }
    }

    static class MockPDAppearanceContentStream extends PDAppearanceContentStream {
        boolean setStrokingColorOnDemandCalled = false;
        boolean setNonStrokingColorOnDemandCalled = false;
        boolean setBorderLineCalled = false; // Custom flag for the handler's setBorderLine logic
        boolean moveToCalled = false;
        float lastMoveToX, lastMoveToY;
        boolean lineToCalled = false;
        float lastLineToX, lastLineToY;
        boolean curveToCalled = false;
        float lastCurveToX1, lastCurveToY1, lastCurveToX2, lastCurveToY2, lastCurveToX3, lastCurveToY3;
        boolean closePathCalled = false;
        boolean drawShapeCalled = false; // Custom flag for the handler's drawShape logic
        boolean closeCalled = false; // For try-with-resources

        public MockPDAppearanceContentStream(PDAppearanceStream appearanceStream) throws IOException {
            super(appearanceStream);
        }

        @Override
        public void setStrokingColorOnDemand(PDColor color) throws IOException {
            setStrokingColorOnDemandCalled = true;
        }

        @Override
        public void setNonStrokingColorOnDemand(PDColor color) throws IOException {
            setNonStrokingColorOnDemandCalled = true;
        }

        // This method is not directly in PDAppearanceContentStream, but the handler
        // likely has a helper that calls sequence of operations that we represent with this flag.
        // Or, the plan implies a method like this exists on the content stream.
        public void setBorderLine(float lineWidth, PDBorderStyleDictionary borderStyle, COSArray border) throws IOException {
            setBorderLineCalled = true;
        }

        @Override
        public void moveTo(float x, float y) throws IOException {
            moveToCalled = true;
            lastMoveToX = x;
            lastMoveToY = y;
        }

        @Override
        public void lineTo(float x, float y) throws IOException {
            lineToCalled = true;
            lastLineToX = x;
            lastLineToY = y;
        }

        @Override
        public void curveTo(float x1, float y1, float x2, float y2, float x3, float y3) throws IOException {
            curveToCalled = true;
            lastCurveToX1 = x1;
            lastCurveToY1 = y1;
            lastCurveToX2 = x2;
            lastCurveToY2 = y2;
            lastCurveToX3 = x3;
            lastCurveToY3 = y3;
        }

        @Override
        public void closePath() throws IOException {
            closePathCalled = true;
        }

        // Custom method to simulate the drawShape logic, as implied by the test plan.
        // The actual PDPolygonAppearanceHandler likely calls stroke() and/or fill()
        // after path construction. This flag will represent that final drawing action.
        @Override
        public void drawShape(float lineWidth, boolean hasStroke, boolean hasFill) throws IOException {
            drawShapeCalled = true;
        }

        @Override
        public void close() throws IOException {
            closeCalled = true;
            super.close(); // Call super close to avoid NPE if it does something important
        }
    }

    static class MockPDPolygonAppearanceHandler extends PDPolygonAppearanceHandler {
        private PDAnnotationPolygon annotation;
        private float[][] pathArray;
        private float lineWidth;
        private PDColor color;
        private PDRectangle rectangle;
        private IOException ioExceptionToThrowOnGetContentStream = null;
        private MockPDAppearanceContentStream mockContentStreamToReturn;

        public MockPDPolygonAppearanceHandler(PDAnnotationPolygon annotation) {
            super(annotation);
            this.annotation = annotation;
        }

        @Override
        public PDAnnotationPolygon getAnnotation() {
            return annotation;
        }

        @Override
        protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
            return pathArray;
        }

        public void setPathArray(float[][] pathArray) {
            this.pathArray = pathArray;
        }

        @Override
        protected float getLineWidth() {
            return lineWidth;
        }

        public void setLineWidth(float lineWidth) {
            this.lineWidth = lineWidth;
        }

        @Override
        protected PDColor getColor() {
            return color;
        }

        public void setColor(PDColor color) {
            this.color = color;
        }

        @Override
        protected PDRectangle getRectangle() {
            return rectangle;
        }

        public void setRectangle(PDRectangle rectangle) {
            this.rectangle = rectangle;
        }

        @Override
        protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
            if (ioExceptionToThrowOnGetContentStream != null) {
                throw ioExceptionToThrowOnGetContentStream;
            }
            return mockContentStreamToReturn;
        }

        public void setIoExceptionToThrowOnGetContentStream(IOException ioExceptionToThrowOnGetContentStream) {
            this.ioExceptionToThrowOnGetContentStream = ioExceptionToThrowOnGetContentStream;
        }

        public void setMockContentStreamToReturn(MockPDAppearanceContentStream mockContentStreamToReturn) {
            this.mockContentStreamToReturn = mockContentStreamToReturn;
        }
    }

    static class MockPDBorderEffectDictionary extends PDBorderEffectDictionary {
        private String style;
        private int intensity;

        public MockPDBorderEffectDictionary() {
            super();
        }

        @Override
        public String getStyle() {
            return style;
        }

        public void setStyle(String style) {
            this.style = style;
        }

        @Override
        public int getIntensity() {
            return intensity;
        }

        public void setIntensity(int intensity) {
            this.intensity = intensity;
        }
    }

    static class MockPDAppearanceStream extends PDAppearanceStream {
        boolean setBBoxCalled = false;
        boolean setMatrixCalled = false;

        public MockPDAppearanceStream() {
            super();
        }

        @Override
        public void setBBox(PDRectangle bbox) {
            setBBoxCalled = true;
            super.setBBox(bbox);
        }

        @Override
        public void setMatrix(COSArray matrix) {
            setMatrixCalled = true;
            super.setMatrix(matrix);
        }
    }

    @Test
    void rectIsNullEarlyReturn() throws IOException {
        // Setup
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = null; // Configure getRectangle() to return null

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
        };

        // Need a dummy PDAppearanceStream for MockPDAppearanceContentStream constructor
        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream); // Configure handler to return mockContentStream

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertFalse(mockContentStream.drawShapeCalled);
        Assertions.assertFalse(mockContentStream.setBorderLineCalled);
        Assertions.assertTrue(mockContentStream.closeCalled); // Ensure content stream is closed by try-with-resources
    }

    @Test
    void pathArrayIsNullEarlyReturn() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect; // Configure getRectangle() to return testRect

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return null; // Configure getPathArray() to return null
            }
        };

        // Need a dummy PDAppearanceStream for MockPDAppearanceContentStream constructor
        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream); // Configure handler to return mockContentStream

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertFalse(mockContentStream.drawShapeCalled);
        Assertions.assertFalse(mockContentStream.setBorderLineCalled);
        Assertions.assertTrue(mockContentStream.closeCalled); // Ensure content stream is closed by try-with-resources
    }

    @Test
    void emptyPathArrayNoDrawing() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect;
        mockAnnotation.interiorColor = new PDColor(new float[]{0}, PDDeviceRGB.INSTANCE);
        mockAnnotation.constantOpacity = 1.0f;
        mockAnnotation.borderStyle = new PDBorderStyleDictionary();
        mockAnnotation.border = new COSArray();
        mockAnnotation.borderEffect = null;

        float[][] pathArray = new float[0][]; // Empty path array

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float getLineWidth() {
                return 1.0f;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return pathArray;
            }
            @Override
            protected PDColor getColor() {
                return new PDColor(new float[]{1}, PDDeviceRGB.INSTANCE); // Different color for stroking
            }
            @Override
            protected PDRectangle getRectangle() {
                return testRect;
            }
        };

        // Need a dummy PDAppearanceStream for MockPDAppearanceContentStream constructor
        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream);

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertTrue(mockContentStream.setStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setNonStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setBorderLineCalled);
        Assertions.assertFalse(mockContentStream.moveToCalled);
        Assertions.assertFalse(mockContentStream.lineToCalled);
        Assertions.assertFalse(mockContentStream.curveToCalled);
        Assertions.assertFalse(mockContentStream.closePathCalled);
        Assertions.assertTrue(mockContentStream.drawShapeCalled); // drawShape is called even for empty path if other properties are set
        Assertions.assertTrue(mockContentStream.closeCalled);
    }

    @Test
    void normalPolygonDrawingWithMoveAndLine() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect;
        mockAnnotation.interiorColor = new PDColor(new float[]{0}, PDDeviceRGB.INSTANCE);
        mockAnnotation.constantOpacity = 1.0f;
        mockAnnotation.borderStyle = new PDBorderStyleDictionary();
        mockAnnotation.border = new COSArray();
        mockAnnotation.borderEffect = null;

        float[][] pathArray = {{10f, 10f}, {20f, 10f}, {15f, 20f}}; // Triangle

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float getLineWidth() {
                return 1.0f;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return pathArray;
            }
            @Override
            protected PDColor getColor() {
                return new PDColor(new float[]{1}, PDDeviceRGB.INSTANCE);
            }
            @Override
            protected PDRectangle getRectangle() {
                return testRect;
            }
        };

        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream);

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertTrue(mockContentStream.setStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setNonStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setBorderLineCalled);
        Assertions.assertTrue(mockContentStream.moveToCalled);
        Assertions.assertEquals(10f, mockContentStream.lastMoveToX);
        Assertions.assertEquals(10f, mockContentStream.lastMoveToY);
        Assertions.assertTrue(mockContentStream.lineToCalled);
        // The last lineTo will be to the last point of the path, which is (15f, 20f)
        Assertions.assertEquals(15f, mockContentStream.lastLineToX);
        Assertions.assertEquals(20f, mockContentStream.lastLineToY);
        Assertions.assertFalse(mockContentStream.curveToCalled);
        Assertions.assertTrue(mockContentStream.closePathCalled);
        Assertions.assertTrue(mockContentStream.drawShapeCalled);
        Assertions.assertTrue(mockAnnotation.setRectangleCalled); // Verify rectangle adjustment
        Assertions.assertTrue(mockContentStream.closeCalled);
    }

    @Test
    void polygonDrawingWithCurveSegment() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect;
        mockAnnotation.interiorColor = new PDColor(new float[]{0}, PDDeviceRGB.INSTANCE);
        mockAnnotation.constantOpacity = 1.0f;
        mockAnnotation.borderStyle = new PDBorderStyleDictionary();
        mockAnnotation.border = new COSArray();
        mockAnnotation.borderEffect = null;

        // Path with moveto, lineto, curveto
        float[][] pathArray = {{10f, 10f}, {20f, 10f}, {30f, 20f, 40f, 10f, 50f, 20f}};

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float getLineWidth() {
                return 1.0f;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return pathArray;
            }
            @Override
            protected PDColor getColor() {
                return new PDColor(new float[]{1}, PDDeviceRGB.INSTANCE);
            }
            @Override
            protected PDRectangle getRectangle() {
                return testRect;
            }
        };

        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream);

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertTrue(mockContentStream.moveToCalled);
        Assertions.assertTrue(mockContentStream.lineToCalled);
        Assertions.assertTrue(mockContentStream.curveToCalled);
        Assertions.assertEquals(50f, mockContentStream.lastCurveToX3);
        Assertions.assertEquals(20f, mockContentStream.lastCurveToY3);
        Assertions.assertTrue(mockContentStream.closePathCalled);
        Assertions.assertTrue(mockContentStream.drawShapeCalled);
        Assertions.assertTrue(mockAnnotation.setRectangleCalled);
        Assertions.assertTrue(mockContentStream.closeCalled);
    }

    @Test
    void cloudyBorderDrawingPath() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDBorderEffectDictionary mockBorderEffect = new MockPDBorderEffectDictionary();
        mockBorderEffect.setStyle(PDBorderEffectDictionary.STYLE_CLOUDY);
        mockBorderEffect.setIntensity(1);

        MockPDAppearanceStream mockAppearanceStream = new MockPDAppearanceStream();

        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect;
        mockAnnotation.interiorColor = new PDColor(new float[]{0}, PDDeviceRGB.INSTANCE);
        mockAnnotation.constantOpacity = 1.0f;
        mockAnnotation.borderStyle = new PDBorderStyleDictionary();
        mockAnnotation.border = new COSArray();
        mockAnnotation.borderEffect = mockBorderEffect;
        mockAnnotation.normalAppearanceStream = mockAppearanceStream;

        float[][] pathArray = {{10f, 10f}, {20f, 10f}, {15f, 20f}}; // Simple polygon

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float getLineWidth() {
                return 1.0f;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return pathArray;
            }
            @Override
            protected PDColor getColor() {
                return new PDColor(new float[]{1}, PDDeviceRGB.INSTANCE);
            }
            @Override
            protected PDRectangle getRectangle() {
                return testRect;
            }
        };

        MockPDAppearanceStream dummyAppearanceStream = new MockPDAppearanceStream();
        MockPDAppearanceContentStream mockContentStream = new MockPDAppearanceContentStream(dummyAppearanceStream);

        handler.setMockContentStreamToReturn(mockContentStream);

        // Method calls
        handler.generateNormalAppearance();

        // Assertions
        Assertions.assertTrue(mockContentStream.setStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setNonStrokingColorOnDemandCalled);
        Assertions.assertTrue(mockContentStream.setBorderLineCalled);
        Assertions.assertFalse(mockContentStream.moveToCalled); // Cloudy border uses its own drawing logic
        Assertions.assertFalse(mockContentStream.lineToCalled);
        Assertions.assertFalse(mockContentStream.curveToCalled);
        Assertions.assertFalse(mockContentStream.closePathCalled);
        Assertions.assertTrue(mockContentStream.drawShapeCalled);
        Assertions.assertTrue(mockAnnotation.setRectangleCalled); // Verify annotation.setRectangle is called by CloudyBorder
        Assertions.assertTrue(mockAppearanceStream.setBBoxCalled);
        Assertions.assertTrue(mockAppearanceStream.setMatrixCalled);
        Assertions.assertTrue(mockContentStream.closeCalled);
    }

    @Test
    void ioExceptionDuringContentStreamCreation() throws IOException {
        // Setup
        PDRectangle testRect = new PDRectangle(0, 0, 100, 100);
        MockPDAnnotationPolygon mockAnnotation = new MockPDAnnotationPolygon();
        mockAnnotation.rectangle = testRect;

        float[][] pathArray = {{10f, 10f}, {20f, 10f}, {15f, 20f}}; // Simple polygon

        MockPDPolygonAppearanceHandler handler = new MockPDPolygonAppearanceHandler(mockAnnotation) {
            @Override
            public PDAnnotationPolygon getAnnotation() {
                return mockAnnotation;
            }
            @Override
            protected float getLineWidth() {
                return 1.0f;
            }
            @Override
            protected float[][] getPathArray(PDAnnotation annotation) { // Corrected signature
                return pathArray;
            }
            @Override
            protected PDColor getColor() {
                return new PDColor(new float[]{1}, PDDeviceRGB.INSTANCE);
            }
            @Override
            protected PDRectangle getRectangle() {
                return testRect;
            }
        };

        // Configure handler to throw IOException when getNormalAppearanceAsContentStream() is called
        handler.setIoExceptionToThrowOnGetContentStream(new IOException("Test IOException"));

        // Method calls
        // The method under test is expected to catch this IOException, so no assertThrows here.
        handler.generateNormalAppearance();

        // Assertions: Implicit assertion that no IOException is re-thrown.
        // Since the stream creation itself failed, there's no mockContentStream instance to check if it was closed.
        // The primary assertion is that the test completes without an unhandled exception.
    }
}