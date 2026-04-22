package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NextLine_process_Test {

    @Test
    public void processCallsProcessOperatorAndCompletesSuccessfully() throws Exception {
        // Due to strict constraints (no mocking, no unlisted methods on PDFStreamEngine),
        // it is not possible to assert the exact arguments passed to processOperator or its invocation count.
        // This test primarily verifies that the method executes without an IOException.
        // Assume a PDFStreamEngine instance that allows its processOperator method to complete successfully.
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        NextLine instance = new NextLine(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processThrowsIOExceptionWhenProcessOperatorThrows() throws Exception {
        // Assume a PDFStreamEngine instance can be constructed or configured such that its processOperator
        // method throws an IOException when called. The exact mechanism for this configuration is not
        // provided by the problem statement's DEPENDENCY SIGNATURES or AVAILABLE PROJECT CLASSES.
        PDFStreamEngine throwingPdfStreamEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                throw new IOException("Simulated IOException from processOperator");
            }
        }; // This is a conceptual placeholder for a PDFStreamEngine that throws.
           // In a real scenario without mocking, this would require a specific implementation or setup
           // of PDFStreamEngine that causes it to throw.
        NextLine instance = new NextLine(throwingPdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        Assertions.assertThrows(IOException.class, () -> instance.process(operator, arguments));
    }
}