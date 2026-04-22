package org.apache.pdfbox.contentstream;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_processOperator_Test {

    @Test
    public void happyPathProcessOperator() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        String operation = "test";
        List<COSBase> arguments = new ArrayList<>();
        Operator operator = Operator.getOperator(operation);
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operator, arguments));
    }

    @Test
    public void nullOperationThrowsException() throws Exception {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.processOperator((String) null, arguments));
    }

    @Test
    public void emptyArgumentsList() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        String operation = "test";
        List<COSBase> arguments = new ArrayList<>();
        Operator operator = Operator.getOperator(operation);
        Assertions.assertDoesNotThrow(() -> instance.processOperator(operator, arguments));
    }
}