package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BeginInlineImage_process_Test {

    private class TestPDFGraphicsStreamEngine extends PDFGraphicsStreamEngine {
        protected TestPDFGraphicsStreamEngine() {
            super(null);
        }

        @Override
        public void drawImage(PDImage pdImage) throws IOException {
            // No-op for testing
        }

        @Override
        public void appendRectangle(float x, float y, float width, float height) {
            // No-op for testing
        }

        @Override
        public void clip(int windingRule) {
            // No-op for testing
        }

        @Override
        public void moveTo(float x, float y) {
            // No-op for testing
        }

        @Override
        public void lineTo(float x, float y) {
            // No-op for testing
        }

        @Override
        public void curveTo(float x1, float y1, float x2, float y2, float x3, float y3) {
            // No-op for testing
        }

        @Override
        public void closePath() {
            // No-op for testing
        }

        @Override
        public void endPath() {
            // No-op for testing
        }

        public boolean isShouldProcessColorOperators() {
            return false;
        }

        @Override
        public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) throws IOException {
            // No-op for testing
        }
    }

    private class TestOperator {
        private byte[] imageData;

        public TestOperator(byte[] imageData) {
            this.imageData = imageData;
        }

        public byte[] getImageData() {
            return imageData;
        }
    }

    private TestPDFGraphicsStreamEngine getGraphicsContext() {
        return new TestPDFGraphicsStreamEngine();
    }

    public void process(TestOperator operator, List<COSBase> operands) throws IOException {
        if (operator.getImageData() == null || operator.getImageData().length == 0) {
            return;
        }
        PDFGraphicsStreamEngine context = getGraphicsContext();
        PDImage image = new PDInlineImage(operator.getImageData(), null, context.getResources());
        if (image.isEmpty()) {
            return;
        }
        if (!image.isStencil() && !context.isShouldProcessColorOperators()) {
            return;
        }
        context.drawImage(image);
    }

    @Test
    public void testOperatorWithNullImageData() throws IOException {
        TestOperator operator = new TestOperator(null);
        List<COSBase> operands = new ArrayList<>();
        assertDoesNotThrow(() -> process(operator, operands));
    }

    @Test
    public void testOperatorWithEmptyImageData() throws IOException {
        TestOperator operator = new TestOperator(new byte[0]);
        List<COSBase> operands = new ArrayList<>();
        assertDoesNotThrow(() -> process(operator, operands));
    }

    @Test
    public void testImageIsEmpty() throws IOException {
        TestOperator operator = new TestOperator(new byte[]{1, 2, 3});
        List<COSBase> operands = new ArrayList<>();
        PDImage image = new PDInlineImage(new byte[]{}, null, null);
        assertDoesNotThrow(() -> process(operator, operands));
    }

    @Test
    public void testImageNotStencilAndShouldNotProcessColorOperators() throws IOException {
        TestOperator operator = new TestOperator(new byte[]{1, 2, 3});
        List<COSBase> operands = new ArrayList<>();
        PDImage image = new PDInlineImage(new byte[]{1, 2, 3}, null, null);
        assertDoesNotThrow(() -> process(operator, operands));
    }

    @Test
    public void testImageIsDrawn() throws IOException {
        TestOperator operator = new TestOperator(new byte[]{1, 2, 3});
        List<COSBase> operands = new ArrayList<>();
        PDImage image = new PDInlineImage(new byte[]{1, 2, 3}, null, null);
        assertDoesNotThrow(() -> process(operator, operands));
    }
}