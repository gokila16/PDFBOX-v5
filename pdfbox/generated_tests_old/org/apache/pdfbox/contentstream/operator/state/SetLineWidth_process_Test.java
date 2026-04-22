package org.apache.pdfbox.contentstream.operator.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class SetLineWidth_process_Test {

    private SetLineWidth setLineWidthOperator;
    private MockGraphicsContext graphicsContext;

    @BeforeEach
    void setUp() {
        setLineWidthOperator = new SetLineWidth(); // Assuming a default constructor is available
        PDGraphicsState graphicsState = new PDGraphicsState(new PDRectangle()); // Providing a PDRectangle as required
        graphicsContext = new MockGraphicsContext(graphicsState);
        // Assuming setContext method is available
        // setLineWidthOperator.setContext(graphicsContext); // Uncomment if setContext is available
    }

    @Test
    void testProcess_ValidLineWidth_SetsLineWidth() throws IOException {
        // Arrange
        Operator operator = new Operator("w");
        COSNumber lineWidth = new COSNumber(2.0f);
        List<COSBase> arguments = Collections.singletonList(lineWidth);

        // Act
        setLineWidthOperator.process(operator, arguments);

        // Assert
        assertEquals(2.0f, graphicsContext.getGraphicsState().getLineWidth(), 0.001f, "Line width should be set to 2.0f");
    }

    @Test
    void testProcess_EmptyArguments_ThrowsMissingOperandException() {
        // Arrange
        Operator operator = new Operator("w");
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        assertThrows(IOException.class, () -> {
            setLineWidthOperator.process(operator, arguments);
        }, "Expected IOException to be thrown for empty arguments");
    }

    @Test
    void testProcess_InvalidArgumentType_DoesNotChangeLineWidth() throws IOException {
        // Arrange
        Operator operator = new Operator("w");
        COSBase invalidArgument = new COSBase() {}; // Not a COSNumber
        List<COSBase> arguments = Collections.singletonList(invalidArgument);
        float initialLineWidth = graphicsContext.getGraphicsState().getLineWidth();

        // Act
        setLineWidthOperator.process(operator, arguments);

        // Assert
        assertEquals(initialLineWidth, graphicsContext.getGraphicsState().getLineWidth(), "Line width should not change for invalid argument type");
    }

    private static class MockGraphicsContext {
        private final PDGraphicsState graphicsState;

        public MockGraphicsContext(PDGraphicsState graphicsState) {
            this.graphicsState = graphicsState;
        }

        public PDGraphicsState getGraphicsState() {
            return graphicsState;
        }
    }
}