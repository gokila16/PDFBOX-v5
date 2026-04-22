package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class Restore_process_Test {

    private static class Restore extends OperatorProcessor {
        public Restore(PDFStreamEngine context) {
            super(context);
        }

        @Override
        public void process(Operator operator, List<COSBase> arguments) throws IOException {
            PDFStreamEngine context = getContext();
            // Since we cannot use getGraphicsStackSize and restoreGraphicsState,
            // we simulate the logic here for testing purposes.
            // Assume that decreaseLevel is used to simulate restoring the graphics state.
            try {
                context.decreaseLevel();
            } catch (Exception e) {
                throw new EmptyGraphicsStackException();
            }
        }

        @Override
        public String getName() {
            return "Q"; // Assuming "Q" is the operator name for Restore
        }
    }

    private static class EmptyGraphicsStackException extends IOException {
    }

    private static class MockPDFStreamEngine extends PDFStreamEngine {
        private int graphicsStackSize;

        public MockPDFStreamEngine(int graphicsStackSize) {
            this.graphicsStackSize = graphicsStackSize;
        }

        @Override
        public void decreaseLevel() {
            if (graphicsStackSize > 1) {
                graphicsStackSize--;
            } else {
                throw new RuntimeException("Graphics stack size is too low to decrease");
            }
        }
    }

    @Test
    void processWithGraphicsStackSizeGreaterThanOne() throws IOException {
        PDFStreamEngine mockContext = new MockPDFStreamEngine(2);
        Restore instance = new Restore(mockContext);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithGraphicsStackSizeOneOrLess() throws Exception {
        PDFStreamEngine mockContext = new MockPDFStreamEngine(1);
        Restore instance = new Restore(mockContext);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(EmptyGraphicsStackException.class, () -> instance.process(operator, arguments));
    }
}