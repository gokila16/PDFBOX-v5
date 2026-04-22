package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;

public class PDCaretAppearanceHandler_generateNormalAppearance_Test {

    // --- Helper Stubs and Captured States ---

    /**
     * Stub for PDAppearanceContentStream to capture method calls and prevent UnsupportedOperationException.
     */
    private static class TestAppearanceContentStream extends PDAppearanceContentStream {
        public float[] capturedStrokingColor;
        public float[] capturedNonStrokingColor;
        public boolean closeCalled = false;

        public TestAppearanceContentStream() throws IOException {
            super(null); // Dummy PDDocument
        }

        @Override
        public void setStrokingColor(float[] color) throws IOException {
            this.capturedStrokingColor = color;
        }

        @Override
        public void setNonStrokingColor(float[] color) throws IOException {
            this.capturedNonStrokingColor = color;
        }

        @Override
        public void close() throws IOException {
            this.closeCalled = true;
            // Do not call super.close() as it might try to write to a real stream
        }
        
        // Override other methods that might be called to prevent UnsupportedOperationException
        @Override public void saveGraphicsState() throws IOException {}
        @Override public void restoreGraphicsState() throws IOException {}
        @Override public void setLineCap(int lineCap) throws IOException {}
        @Override public void setLineJoin(int lineJoin) throws IOException {}
        @Override public void setLineWidth(float lineWidth) throws IOException {}
        @Override public void setMiterLimit(float miterLimit) throws IOException {}
        @Override public void setGraphicsStateParameters(COSName dictionaryName) throws IOException {}
        @Override public void transform(Matrix matrix) throws IOException {}
        @Override public void drawLine(float xStart, float yStart, float xEnd, float yEnd) throws IOException {}
        @Override public void fillRect(float x, float y, float width, float height) throws IOException {}
        @Override public void appendRawCommands(String commands) throws IOException {}
        @Override public void beginText() throws IOException {}
        @Override public void endText() throws IOException {}
        @Override public void setFont
.pdfbox.pdmodel.font.PDFont font, float fontSize) throws IOException {}
        @Override public void showText(String text) throws IOException {}
        @Override public void moveTo(float x, float y) throws IOException {}
        @Override public void curveTo(float x1, float y1, float x2, float y2, float x3, float y3) throws IOException {}
        @Override public void closePath() throws IOException {}
        @Override public void fill() throws IOException {}
    }

    /**
     * Stub for PDAppearanceStream to capture setBBox and setMatrix calls.
     */
    private static class TestPDAppearanceStream extends PDAppearanceStream {
        public PDRectangle capturedBBox;
        public AffineTransform capturedMatrix;
        public Matrix returnMatrix; // For getMatrix()

        public TestPDAppearanceStream() {
            super();
        }

        @Override
        public void setBBox(PDRectangle bbox) {
            this.capturedBBox = bbox;
        }

        @Override
        public void setMatrix(AffineTransform matrix) {
            this.capturedMatrix = matrix;
        }

        @Override
        public Matrix getMatrix() {
            return returnMatrix;
        }
    }

    /**
     * Stub for PDAnnotationCaret to control COSObject behavior and capture setRectangle calls.
     */
    private static class TestPDAnnotationCaret extends PDAnnotationCaret {
        private boolean containsRD = false;
        private PDAppearanceStream normalAppearanceStream;
        private PDRectangle capturedSetRectangle; // To capture setRectangle calls

        public TestPDAnnotationCaret() {
            super();
        }

        public void setContainsRD(boolean containsRD) {
            this.containsRD = containsRD;
        }

        @Override
        public org.apache.pdfbox.cos.COSDictionary getCOSObject() {
            // Anonymous COSDictionary to override containsKey
            return new org.apache.pdfbox.cos.COSDictionary() {
                @Override
                public boolean containsKey(COSName key) {
                    if (COSName.RD.equals(key)) {
                        return containsRD;
                    }
                    return super.containsKey(key);
                }
            };
        }

        public void setNormalAppearanceStream(PDAppearanceStream stream) {
            this.normalAppearanceStream = stream;
        }

        @Override
        public PDAppearanceStream getNormalAppearanceStream() {
            return normalAppearanceStream;
        }

        @Override
        public void setRectangle(PDRectangle rectangle) {
            this.capturedSetRectangle = rectangle;
        }

        // Add a getter for the captured rectangle for assertions
        public PDRectangle getCapturedSetRectangle() {
            return capturedSetRectangle;
        }
    }

    // Test methods implementation

    @Test
    public void generateNormalAppearance_rdPresent_noMatrixUpdate() throws IOException {
        // Setup:
        // - Create a stub PDAnnotationCaret instance.
        TestPDAnnotationCaret annotation = new TestPDAnnotationCaret();
        // - Configure annotation.getCOSObject().containsKey(COSName.RD) to return true.
        annotation.setContainsRD(true);
        // - Create a stub PDAppearanceContentStream instance to capture method calls.
        TestAppearanceContentStream contentStream = new TestAppearanceContentStream();
        // - Create a PDRectangle instance with width 100 and height 50.
        PDRectangle rect = new PDRectangle(100, 50); // Using PDRectangle directly
        // - Create a stub PDAppearanceStream instance to capture setBBox calls.
        TestPDAppearanceStream pdAppearanceStream = new TestPDAppearanceStream();
        annotation.setNormalAppearanceStream(pdAppearanceStream); // Link annotation to its appearance stream

        // - Create an anonymous subclass of PDCaretAppearanceHandler to override:
        PDCaretAppearanceHandler handler = new PDCaretAppearanceHandler(annotation) {
            @Override
            protected PDAnnotationCaret getAnnotation() {
                return annotation;
            }

            @Override
            protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
                return contentStream;
            }

            @Override
            protected float[] getColor() {
                return new float[]{1.0f, 0.0f, 0.0f};
            }

            @Override
            protected PDRectangle getRectangle() {
                return rect; // Provide the initial rectangle to the handler
            }
        };

        // Method calls:
        // - PDCaretAppearanceHandler.generateNormalAppearance()
        handler.generateNormalAppearance();

        // Assertions:
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedStrokingColor);
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setNonStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedNonStrokingColor);
        // - Assertions.assertEquals(PDRectangle, PDAppearanceStream.setBBox(PDRectangle), new PDRectangle(100, 50))
        Assertions.assertNotNull(pdAppearanceStream.capturedBBox);
        PDRectangle expectedBBox = new PDRectangle(0, 0, 100, 50); // Expected bbox is (0,0,100,50)
        Assertions.assertEquals(expectedBBox, pdAppearanceStream.capturedBBox);
        // - Assertions.assertFalse(PDAppearanceStream.setMatrix(AffineTransform) was called)
        Assertions.assertNull(pdAppearanceStream.capturedMatrix);
        // - Assert that annotation.setRectangle was NOT called
        Assertions.assertNull(annotation.getCapturedSetRectangle());
    }

    @Test
    public void generateNormalAppearance_rdNotPresent_heightLessThan50_matrixUpdated() throws IOException {
        // Setup:
        // - Create a stub PDAnnotationCaret instance.
        TestPDAnnotationCaret annotation = new TestPDAnnotationCaret();
        // - Configure annotation.getCOSObject().containsKey(COSName.RD) to return false.
        annotation.setContainsRD(false);
        // - Create a stub PDAppearanceContentStream instance to capture method calls.
        TestAppearanceContentStream contentStream = new TestAppearanceContentStream();
        // - Create a PDRectangle instance with lowerLeftX 0, lowerLeftY 0, width 100, height 20.
        PDRectangle rect = new PDRectangle(0, 0, 100, 20); // Using PDRectangle directly
        // - Create a stub PDAppearanceStream instance to capture setBBox and setMatrix calls.
        TestPDAppearanceStream pdAppearanceStream = new TestPDAppearanceStream();
        annotation.setNormalAppearanceStream(pdAppearanceStream);
        // - Create a stub Matrix instance, configuring createAffineTransform() to return new AffineTransform().
        Matrix matrixStub = new Matrix() {
            @Override
            public AffineTransform createAffineTransform() {
                return new AffineTransform();
            }
        };
        // - Configure pdAppearanceStream.getMatrix() to return the stub Matrix.
        pdAppearanceStream.returnMatrix = matrixStub;

        // - Create an anonymous subclass of PDCaretAppearanceHandler as in test 1.
        PDCaretAppearanceHandler handler = new PDCaretAppearanceHandler(annotation) {
            @Override
            protected PDAnnotationCaret getAnnotation() {
                return annotation;
            }

            @Override
            protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
                return contentStream;
            }

            @Override
            protected float[] getColor() {
                return new float[]{1.0f, 0.0f, 0.0f};
            }

            @Override
            protected PDRectangle getRectangle() {
                return rect; // Provide the initial rectangle to the handler
            }
        };

        // Method calls:
        // - PDCaretAppearanceHandler.generateNormalAppearance()
        handler.generateNormalAppearance();

        // Assertions:
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedStrokingColor);
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setNonStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedNonStrokingColor);
        // - Assertions.assertEquals(PDRectangle, PDAppearanceStream.setBBox(PDRectangle), new PDRectangle(-2, -2, 104, 24)) // rd = 20/10 = 2
        Assertions.assertNotNull(pdAppearanceStream.capturedBBox);
        PDRectangle expectedBBox = new PDRectangle(-2, -2, 104, 24); // rd = 20/10 = 2
        Assertions.assertEquals(expectedBBox, pdAppearanceStream.capturedBBox);
        // - Assertions.assertTrue(PDAppearanceStream.setMatrix(AffineTransform) was called with new AffineTransform())
        Assertions.assertNotNull(pdAppearanceStream.capturedMatrix);
        Assertions.assertEquals(new AffineTransform(), pdAppearanceStream.capturedMatrix);
        // - Assert that annotation.setRectangle was called with the updated rectangle
        Assertions.assertNotNull(annotation.getCapturedSetRectangle());
        PDRectangle expectedAnnotationRect = new PDRectangle(-2, -2, 104, 24);
        Assertions.assertEquals(expectedAnnotationRect, annotation.getCapturedSetRectangle());
    }

    @Test
    public void generateNormalAppearance_rdNotPresent_heightGreaterThanOrEqualTo50_matrixUpdated() throws IOException {
        // Setup:
        // - Create a stub PDAnnotationCaret instance.
        TestPDAnnotationCaret annotation = new TestPDAnnotationCaret();
        // - Configure annotation.getCOSObject().containsKey(COSName.RD) to return false.
        annotation.setContainsRD(false);
        // - Create a stub PDAppearanceContentStream instance to capture method calls.
        TestAppearanceContentStream contentStream = new TestAppearanceContentStream();
        // - Create a PDRectangle instance with lowerLeftX 0, lowerLeftY 0, width 100, height 60.
        PDRectangle rect = new PDRectangle(0, 0, 100, 60); // Using PDRectangle directly
        // - Create a stub PDAppearanceStream instance to capture setBBox and setMatrix calls.
        TestPDAppearanceStream pdAppearanceStream = new TestPDAppearanceStream();
        annotation.setNormalAppearanceStream(pdAppearanceStream);
        // - Create a stub Matrix instance, configuring createAffineTransform() to return new AffineTransform().
        Matrix matrixStub = new Matrix() {
            @Override
            public AffineTransform createAffineTransform() {
                return new AffineTransform();
            }
        };
        // - Configure pdAppearanceStream.getMatrix() to return the stub Matrix.
        pdAppearanceStream.returnMatrix = matrixStub;

        // - Create an anonymous subclass of PDCaretAppearanceHandler as in test 1.
        PDCaretAppearanceHandler handler = new PDCaretAppearanceHandler(annotation) {
            @Override
            protected PDAnnotationCaret getAnnotation() {
                return annotation;
            }

            @Override
            protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
                return contentStream;
            }

            @Override
            protected float[] getColor() {
                return new float[]{1.0f, 0.0f, 0.0f};
            }

            @Override
            protected PDRectangle getRectangle() {
                return rect; // Provide the initial rectangle to the handler
            }
        };

        // Method calls:
        // - PDCaretAppearanceHandler.generateNormalAppearance()
        handler.generateNormalAppearance();

        // Assertions:
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedStrokingColor);
        // - Assertions.assertArrayEquals(float[], PDAppearanceContentStream.setNonStrokingColor(float[]), new float[]{1.0f, 0.0f, 0.0f})
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, contentStream.capturedNonStrokingColor);
        // - Assertions.assertEquals(PDRectangle, PDAppearanceStream.setBBox(PDRectangle), new PDRectangle(-5, -5, 110, 70)) // rd = 5
        Assertions.assertNotNull(pdAppearanceStream.capturedBBox);
        PDRectangle expectedBBox = new PDRectangle(-5, -5, 110, 70); // rd = 5
        Assertions.assertEquals(expectedBBox, pdAppearanceStream.capturedBBox);
        // - Assertions.assertTrue(PDAppearanceStream.setMatrix(AffineTransform) was called with new AffineTransform())
        Assertions.assertNotNull(pdAppearanceStream.capturedMatrix);
        Assertions.assertEquals(new AffineTransform(), pdAppearanceStream.capturedMatrix);
        // - Assert that annotation.setRectangle was called with the updated rectangle
        Assertions.assertNotNull(annotation.getCapturedSetRectangle());
        PDRectangle expectedAnnotationRect = new PDRectangle(-5, -5, 110, 70);
        Assertions.assertEquals(expectedAnnotationRect, annotation.getCapturedSetRectangle());
    }

    @Test
    public void generateNormalAppearance_ioExceptionDuringContentStreamCreation() throws Exception {
        // Setup:
        // - Create a stub PDAnnotationCaret instance.
        TestPDAnnotationCaret annotation = new TestPDAnnotationCaret();
        // - Set a dummy rectangle for the handler to retrieve, as getRectangle() is called by the handler
        PDRectangle rect = new PDRectangle(100, 50);
        // - Create an anonymous subclass of PDCaretAppearanceHandler to override:
        PDCaretAppearanceHandler handler = new PDCaretAppearanceHandler(annotation) {
            @Override
            protected PDAnnotationCaret getAnnotation() {
                return annotation;
            }

            @Override
            protected PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
                // - getNormalAppearanceAsContentStream() to throw new IOException("Test IOException").
                throw new IOException("Test IOException");
            }

            @Override
            protected float[] getColor() {
                return new float[]{1.0f, 0.0f, 0.0f};
            }

            @Override
            protected PDRectangle getRectangle() {
                // - getRectangle() to return new PDRectangle(100, 50).
                return rect;
            }
        };

        // Method calls:
        // - PDCaretAppearanceHandler.generateNormalAppearance()
        // Assertions:
        // - Assertions.assertDoesNotThrow(() -> PDCaretAppearanceHandler.generateNormalAppearance()) // Verifies no IOException propagates
        Assertions.assertDoesNotThrow(() -> handler.generateNormalAppearance());
    }
}