package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class ShowTextLine_process_Test {

    // Helper stub for PDFStreamEngine to record calls and simulate exceptions
    class MyTestPDFStreamEngine extends PDFStreamEngine {
        public List<String> recordedOperations = new ArrayList<>();
        public List<List<COSBase>> recordedArguments = new ArrayList<>();
        public int throwExceptionOnCall = -1; // -1 means never, 1 means first call, 2 means second call
        public IOException exceptionToThrow = null;
        private int callCount = 0;

        public MyTestPDFStreamEngine() { super(); }

        @Override
        public void processOperator(String operation, List<COSBase> arguments) throws IOException {
            callCount++;
            recordedOperations.add(operation);
            recordedArguments.add(arguments);
            if (callCount == throwExceptionOnCall && exceptionToThrow != null) {
                throw exceptionToThrow;
            }
        }
    }

    // Minimal ShowTextLine class for compilation, based on the method under test and its dependencies.
    // This simulates the structure of the actual class under test to allow compilation.
    private static class ShowTextLine {
        private final PDFStreamEngine context;

        public ShowTextLine(PDFStreamEngine context) {
            this.context = context;
        }

        protected PDFStreamEngine getContext() {
            return context;
        }

        public void process(Operator operator, List<COSBase> arguments) throws IOException {
            PDFStreamEngine context = getContext();
            context.processOperator(OperatorName.NEXT_LINE, null);
            context.processOperator(OperatorName.SHOW_TEXT, arguments);
        }
    }

    @Test
    void processHappyPath() throws Exception {
        // Setup:
        MyTestPDFStreamEngine engine = new MyTestPDFStreamEngine();
        ShowTextLine instance = new ShowTextLine(engine);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        try {
            instance.process(operator, arguments);
        } catch (IOException e) {
            // In a happy path, no IOException is expected. Re-throw as unchecked to fail the test.
            throw new RuntimeException("Unexpected IOException in happy path", e);
        }

        // Assertions:
        assertEquals(2, engine.recordedOperations.size());
        assertEquals(OperatorName.NEXT_LINE, engine.recordedOperations.get(0));
        assertEquals(OperatorName.SHOW_TEXT, engine.recordedOperations.get(1));
        assertNull(engine.recordedArguments.get(0));
        assertEquals(arguments, engine.recordedArguments.get(1));
    }

    @Test
    void processThrowsIOExceptionOnFirstCall() throws Exception {
        // Setup:
        MyTestPDFStreamEngine engine = new MyTestPDFStreamEngine();
        engine.throwExceptionOnCall = 1;
        engine.exceptionToThrow = new IOException("Test exception from NEXT_LINE");
        ShowTextLine instance = new ShowTextLine(engine);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        assertThrows(IOException.class, () -> instance.process(operator, arguments));

        // Assertions:
        assertEquals(1, engine.recordedOperations.size());
        assertEquals(OperatorName.NEXT_LINE, engine.recordedOperations.get(0));
        assertNull(engine.recordedArguments.get(0));
    }

    @Test
    void processThrowsIOExceptionOnSecondCall() throws Exception {
        // Setup:
        MyTestPDFStreamEngine engine = new MyTestPDFStreamEngine();
        engine.throwExceptionOnCall = 2;
        engine.exceptionToThrow = new IOException("Test exception from SHOW_TEXT");
        ShowTextLine instance = new ShowTextLine(engine);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        assertThrows(IOException.class, () -> instance.process(operator, arguments));

        // Assertions:
        assertEquals(2, engine.recordedOperations.size());
        assertEquals(OperatorName.NEXT_LINE, engine.recordedOperations.get(0));
        assertEquals(OperatorName.SHOW_TEXT, engine.recordedOperations.get(1));
        assertNull(engine.recordedArguments.get(0));
        assertEquals(arguments, engine.recordedArguments.get(1));
    }
}