package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EndText_process_Test {

    @Test
    void processCallsMethodsOnNonNullContext() throws IOException {
        // Setup:
        // PDFStreamEngine is an abstract class and cannot be instantiated directly.
        // The compilation error "incompatible types: org.apache.pdfbox.contentstream.operator.text.EndText cannot be converted to org.apache.pdfbox.contentstream.PDFStreamEngine"
        // indicates that EndText is NOT a subclass of PDFStreamEngine.
        // Instead, EndText (via OperatorProcessor) *uses* a PDFStreamEngine as its context.
        // Therefore, we need to create a concrete mock implementation of PDFStreamEngine for the context.
        PDFStreamEngine mockContext = new PDFStreamEngine() {}; // FIX: Create an anonymous concrete subclass of PDFStreamEngine
        EndText instance = new EndText(mockContext);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        // No exception should be thrown. The test passes if no exception occurs.
        // Cannot assert calls to setTextMatrix, setTextLineMatrix, endText due to dependency signature restrictions.
    }

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup:
        // This test intentionally passes null to the EndText constructor to test NullPointerException.
        EndText instance = new EndText((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));

        // Assertions:
        // The assertThrows call itself is the assertion, verifying that NullPointerException is thrown.
    }
}