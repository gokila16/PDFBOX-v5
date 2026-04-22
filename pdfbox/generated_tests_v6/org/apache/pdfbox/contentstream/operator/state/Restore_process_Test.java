package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class Restore_process_Test {

    @Test
    void happyPathTest() throws Exception {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        context.decreaseLevel(); // Simulate a graphics stack size of 2
        Restore restore = new Restore(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertDoesNotThrow(() -> restore.process(operator, arguments));
    }

    @Test
    void emptyGraphicsStackExceptionTest() throws Exception {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        Restore restore = new Restore(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(EmptyGraphicsStackException.class, () -> restore.process(operator, arguments));
    }

    @Test
    void nullOperatorTest() throws Exception {
        PDFStreamEngine context = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        Restore restore = new Restore(context);
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> restore.process(null, arguments));
    }
}