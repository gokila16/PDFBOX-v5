package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The class under test (CloseFillNonZeroAndStrokePath) and its dependencies (PDFGraphicsStreamEngine, PDFStreamEngine, OperatorName)
// are assumed to be available in the classpath for compilation, as per standard JUnit testing practices.
// Their definitions are not included here as per the output format and hard rules.

public class CloseFillNonZeroAndStrokePath_process_Test {

    @Test
    void processWithNullContextThrowsNullPointerException() throws Exception {
        // Setup:
        // The constructor argument is cast to PDFGraphicsStreamEngine as implied by the comment and Hard Rule 6.
        org.apache.pdfbox.contentstream.operator.graphics.CloseFillNonZeroAndStrokePath instance = new org.apache.pdfbox.contentstream.operator.graphics.CloseFillNonZeroAndStrokePath((org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        // Method calls and Assertions:
        // The lambda expression captures the call to the process method.
        // This covers Branch 1 where getContext() returns null, leading to a NullPointerException
        // when context.processOperator is invoked.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}