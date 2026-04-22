package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextHorizontalScaling_process_Test {

    // Assuming SetTextHorizontalScaling is in the same package or implicitly available.
    // If not, an import would be needed, but the plan explicitly forbids additional imports.

    @Test
    public void processThrowsMissingOperandExceptionWhenArgumentsIsEmpty() throws Exception {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void processReturnsWhenFirstArgumentIsNotCOSNumber() throws Exception {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSBase nonNumberBase = (COSBase) null; // Operator is not a COSBase, so we use null as a non-COSNumber COSBase
        arguments.add(nonNumberBase);

        // Assertions:
        // No exception should be thrown, and the method should return normally.
        // Since the method is void and has no observable side effects in this path
        // (due to the early return and the null PDFStreamEngine in the receiver),
        // the absence of an exception is the primary assertion.
        // A more robust test would involve mocking the PDFStreamEngine, but that's not allowed.
        // For now, we assert that no exception is thrown.
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    public void processThrowsNullPointerExceptionWhenFirstArgumentIsCOSNumberAndContextIsNull() throws Exception {
        // Setup:
        SetTextHorizontalScaling instance = new SetTextHorizontalScaling(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.0");
        arguments.add(cosNumber);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}