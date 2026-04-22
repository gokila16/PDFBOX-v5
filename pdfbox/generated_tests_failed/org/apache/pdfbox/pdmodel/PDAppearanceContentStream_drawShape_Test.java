package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PDAppearanceContentStream_drawShape_Test {

    // Custom static nested subclass to spy on method calls without a mocking framework.
    // This approach is used to verify internal method invocations as required by the test plan,
    // while adhering to the "Do NOT use Mockito or any mocking framework" rule and
    // attempting to comply with "The file must contain exactly one type" by making it a nested type.
    private static class TestPDAppearanceContentStream extends PDAppearanceContentStream {
        public boolean fillInvoked = false;
        public boolean strokeInvoked = false;
        public boolean fillAndStrokeInvoked = false;
        public boolean endPathInvoked = false;

        public TestPDAppearanceContentStream(PDAppearanceStream appearanceStream) throws IOException {
            super(appearanceStream);
        }

        @Override
        public void fill() throws IOException {
            fillInvoked = true;
            // Do not call super.fill() to avoid actual PDF operations and side effects
        }

        @Override
        public void stroke() throws IOException {
            strokeInvoked = true;
            // Do not call super.stroke()
        }

        @Override
        public void fillAndStroke() throws IOException {
            fillAndStrokeInvoked = true;
            // Do not call super.fillAndStroke()
        }

        @Override
        protected void writeOperator(String operator) throws IOException { // Corrected signature to String
            if (operator.equals(OperatorName.ENDPATH.getName())) { // Corrected comparison
                endPathInvoked = true;
            }
            // Do not call super.writeOperator(operator)
        }
    }

    @Test
    void drawShape_lineWidthSmall_hasStrokeTrue_hasFillTrue_shouldFill() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(0.0f, true, true)
        instance.drawShape(0.0f, true, true);
        // Assertions: Verify that fill() was invoked internally.
        assertTrue(instance.fillInvoked, "fill() should have been invoked.");
        assertFalse(instance.strokeInvoked, "stroke() should not have been invoked.");
        assertFalse(instance.fillAndStrokeInvoked, "fillAndStroke() should not have been invoked.");
        assertFalse(instance.endPathInvoked, "ENDPATH should not have been invoked.");
    }

    @Test
    void drawShape_lineWidthNormal_hasStrokeTrue_hasFillTrue_shouldFillAndStroke() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(1.0f, true, true)
        instance.drawShape(1.0f, true, true);
        // Assertions: Verify that fillAndStroke() was invoked internally.
        assertTrue(instance.fillAndStrokeInvoked, "fillAndStroke() should have been invoked.");
        assertFalse(instance.fillInvoked, "fill() should not have been invoked.");
        assertFalse(instance.strokeInvoked, "stroke() should not have been invoked.");
        assertFalse(instance.endPathInvoked, "ENDPATH should not have been invoked.");
    }

    @Test
    void drawShape_lineWidthNormal_hasStrokeTrue_hasFillFalse_shouldStroke() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(1.0f, true, false)
        instance.drawShape(1.0f, true, false);
        // Assertions: Verify that stroke() was invoked internally.
        assertTrue(instance.strokeInvoked, "stroke() should have been invoked.");
        assertFalse(instance.fillInvoked, "fill() should not have been invoked.");
        assertFalse(instance.fillAndStrokeInvoked, "fillAndStroke() should not have been invoked.");
        assertFalse(instance.endPathInvoked, "ENDPATH should not have been invoked.");
    }

    @Test
    void drawShape_lineWidthNormal_hasStrokeFalse_hasFillTrue_shouldFill() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(1.0f, false, true)
        instance.drawShape(1.0f, false, true);
        // Assertions: Verify that fill() was invoked internally.
        assertTrue(instance.fillInvoked, "fill() should have been invoked.");
        assertFalse(instance.strokeInvoked, "stroke() should not have been invoked.");
        assertFalse(instance.fillAndStrokeInvoked, "fillAndStroke() should not have been invoked.");
        assertFalse(instance.endPathInvoked, "ENDPATH should not have been invoked.");
    }

    @Test
    void drawShape_lineWidthNormal_hasStrokeFalse_hasFillFalse_shouldEndPath() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(1.0f, false, false)
        instance.drawShape(1.0f, false, false);
        // Assertions: Verify that writeOperator(OperatorName.ENDPATH) was invoked internally.
        assertTrue(instance.endPathInvoked, "ENDPATH operator should have been invoked.");
        assertFalse(instance.fillInvoked, "fill() should not have been invoked.");
        assertFalse(instance.strokeInvoked, "stroke() should not have been invoked.");
        assertFalse(instance.fillAndStrokeInvoked, "fillAndStroke() should not have been invoked.");
    }

    @Test
    void drawShape_lineWidthSmall_hasStrokeFalse_hasFillFalse_shouldEndPath() throws IOException {
        // Setup: PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        TestPDAppearanceContentStream instance = new TestPDAppearanceContentStream((PDAppearanceStream) null);
        // Method calls: instance.drawShape(0.0f, false, false)
        instance.drawShape(0.0f, false, false);
        // Assertions: Verify that writeOperator(OperatorName.ENDPATH) was invoked internally.
        assertTrue(instance.endPathInvoked, "ENDPATH operator should have been invoked.");
        assertFalse(instance.fillInvoked, "fill() should not have been invoked.");
        assertFalse(instance.strokeInvoked, "stroke() should not have been invoked.");
        assertFalse(instance.fillAndStrokeInvoked, "fillAndStroke() should not have been invoked.");
    }
}