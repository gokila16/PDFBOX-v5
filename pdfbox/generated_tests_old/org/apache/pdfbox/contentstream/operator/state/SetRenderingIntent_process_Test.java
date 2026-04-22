package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.exception.MissingOperandException;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetRenderingIntent_process_Test {

    private SetRenderingIntent setRenderingIntent;
    private MockGraphicsState mockGraphicsState;

    @BeforeEach
    void setUp() {
        setRenderingIntent = new SetRenderingIntent(new MockPDFStreamEngine());
        mockGraphicsState = new MockGraphicsState();
        // Assuming setContext is a method that sets the graphics state
        setRenderingIntent.setContext(new MockContext(mockGraphicsState));
    }

    @Test
    void testProcess_EmptyOperands_ThrowsMissingOperandException() {
        Operator operator = new Operator("SetRenderingIntent");
        List<COSBase> emptyOperands = Collections.emptyList();

        assertThrows(MissingOperandException.class, () -> {
            setRenderingIntent.process(operator, emptyOperands);
        });
    }

    @Test
    void testProcess_NonCOSNameOperand_DoesNotChangeRenderingIntent() throws IOException {
        Operator operator = new Operator("SetRenderingIntent");
        List<COSBase> nonCOSNameOperands = List.of(new COSBase() {});

        // Capture the initial rendering intent
        RenderingIntent initialIntent = mockGraphicsState.getRenderingIntent();

        // Process the operator with a non-COSName operand
        setRenderingIntent.process(operator, nonCOSNameOperands);

        // Assert that the rendering intent has not changed
        assertEquals(initialIntent, mockGraphicsState.getRenderingIntent());
    }

    @Test
    void testProcess_COSNameOperand_SetsRenderingIntentCorrectly() throws IOException {
        Operator operator = new Operator("SetRenderingIntent");
        COSName validCOSName = COSName.getPDFName("AbsoluteColorimetric");
        List<COSBase> validOperands = List.of(validCOSName);

        // Process the operator with a valid COSName operand
        setRenderingIntent.process(operator, validOperands);

        // Assert that the rendering intent is set correctly
        assertEquals(RenderingIntent.ABSOLUTE_COLORIMETRIC, mockGraphicsState.getRenderingIntent());
    }

    // Mock classes for testing
    private static class MockGraphicsState {
        private RenderingIntent renderingIntent;

        public RenderingIntent getRenderingIntent() {
            return renderingIntent;
        }

        public void setRenderingIntent(RenderingIntent renderingIntent) {
            this.renderingIntent = renderingIntent;
        }
    }

    private static class MockContext {
        private final MockGraphicsState graphicsState;

        public MockContext(MockGraphicsState graphicsState) {
            this.graphicsState = graphicsState;
        }

        public MockGraphicsState getGraphicsState() {
            return graphicsState;
        }
    }

    // Mock PDFStreamEngine for testing
    private static class MockPDFStreamEngine extends org.apache.pdfbox.contentstream.PDFStreamEngine {
        public MockPDFStreamEngine() {
            super();
        }
    }
}