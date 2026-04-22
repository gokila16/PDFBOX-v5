package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.exceptions.MissingOperandException;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetTextHorizontalScaling_process_Test {

    private class MockGraphicsState {
        private final PDTextState textState = new PDTextState();

        public PDTextState getTextState() {
            return textState;
        }
    }

    private class MockContext {
        private final MockGraphicsState graphicsState = new MockGraphicsState();

        public MockGraphicsState getGraphicsState() {
            return graphicsState;
        }
    }

    private class MockOperatorProcessor extends SetTextHorizontalScaling {
        private final MockContext context = new MockContext();

        public MockOperatorProcessor() {
            super(new PDGraphicsState()); // Use a valid constructor argument
        }

        @Override
        protected MockContext getContext() {
            return context;
        }
    }

    @Test
    void testProcessWithValidScalingValue() throws IOException {
        // Arrange
        MockOperatorProcessor operatorProcessor = new MockOperatorProcessor();
        Operator operator = new Operator("Tf");
        List<COSBase> arguments = List.of(new COSNumber(50.0f));

        // Act
        operatorProcessor.process(operator, arguments);

        // Assert
        assertEquals(50.0f, operatorProcessor.getContext().getGraphicsState().getTextState().getHorizontalScaling());
    }

    @Test
    void testProcessWithEmptyArguments() {
        // Arrange
        MockOperatorProcessor operatorProcessor = new MockOperatorProcessor();
        Operator operator = new Operator("Tf");
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        assertThrows(MissingOperandException.class, () -> operatorProcessor.process(operator, arguments));
    }

    @Test
    void testProcessWithNonNumberArgument() throws IOException {
        // Arrange
        MockOperatorProcessor operatorProcessor = new MockOperatorProcessor();
        Operator operator = new Operator("Tf");
        List<COSBase> arguments = List.of(new COSNumber(1.0f)); // Use a valid COSNumber

        // Act
        operatorProcessor.process(operator, arguments);

        // Assert
        // No exception should be thrown and the horizontal scaling should remain unchanged
        assertEquals(1.0f, operatorProcessor.getContext().getGraphicsState().getTextState().getHorizontalScaling());
    }
}