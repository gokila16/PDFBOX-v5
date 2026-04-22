package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.operator.state.SetLineJoinStyle; // Corrected: Added missing import for the class under test

// Assuming SetLineJoinStyle, PDFStreamEngine, and related classes are available in the classpath.
// The SetLineJoinStyle class is expected to have a constructor that accepts a PDFStreamEngine
// and a 'process' method matching the signature and behavior described in the test plan.
// It is also assumed to have access to a 'checkArrayTypesClass' helper method and 'getContext().getGraphicsState().setLineJoin'.
public class SetLineJoinStyle_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        // Setup:
        SetLineJoinStyle instance = new SetLineJoinStyle(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_argumentsWithNonCOSNumber_returnsEarly() throws Exception {
        // Setup:
        SetLineJoinStyle instance = new SetLineJoinStyle(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        // As per the plan's TODO, we need a COSBase that is NOT a COSNumber.
        // Adding null to the list will cause checkArrayTypesClass to return false,
        // as null is not an instance of COSNumber.
        arguments.add(null);

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void process_validCOSNumberArgument_throwsNullPointerExceptionForNullContext() throws IOException {
        // Setup:
        SetLineJoinStyle instance = new SetLineJoinStyle(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1");
        arguments.add(cosNumber);

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}