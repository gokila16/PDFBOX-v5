package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState; // This import may not be necessary
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SetLineCapStyle_process_Test {

    private SetLineCapStyle setLineCapStyle;
    private MockGraphicsContext graphicsContext;

    @BeforeEach
    void setUp() {
        // Assuming PDFStreamEngine is a valid constructor argument
        setLineCapStyle = new SetLineCapStyle(); // Adjusted to use default constructor
        PDGraphicsState graphicsState = new PDGraphicsState(new org.apache.pdfbox.pdmodel.common.PDRectangle(0, 0, 0, 0)); // Provide a valid argument
        graphicsContext = new MockGraphicsContext(graphicsState);
        setLineCapStyle.setContext(graphicsContext);
    }

    @Test
    void testProcess_ValidLineCapStyle_SetsLineCap() throws IOException {
        // Arrange
        Operator operator = new Operator("setLineCap");
        List<COSBase> arguments = Collections.singletonList(new COSNumber(1)); // Valid line cap style

        // Act
        setLineCapStyle.process(operator, arguments);

        // Assert
        assertEquals(1, graphicsContext.getGraphicsState().getLineCap(), "The line cap style should be set to 1.");
    }

    @Test
    void testProcess_EmptyArguments_ThrowsMissingOperandException() {
        // Arrange
        Operator operator = new Operator("setLineCap");
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        assertThrows(IOException.class, () -> {
            setLineCapStyle.process(operator, arguments);
        });
    }

    @Test
    void testProcess_InvalidArgumentType_DoesNotChangeLineCap() throws IOException {
        // Arrange
        Operator operator = new Operator("setLineCap");
        List<COSBase> arguments = Collections.singletonList(new COSBase() {}); // Invalid type

        // Act
        setLineCapStyle.process(operator, arguments);

        // Assert
        assertEquals(0, graphicsContext.getGraphicsState().getLineCap(), "The line cap style should remain unchanged.");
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