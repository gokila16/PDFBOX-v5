package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetCharSpacing_process_Test {

    // Assuming SetCharSpacing is in the same package or accessible without explicit import
    // and its constructor takes a PDFStreamEngine (which can be null for these tests).

    @Test
    public void testProcessWithEmptyArguments() throws Exception {
        // Setup:
        SetCharSpacing instance = new SetCharSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void testProcessWithNonCOSNumberLastArgument() throws IOException {
        // Setup:
        SetCharSpacing instance = new SetCharSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        String nonCOSNumber = "not a COSNumber";
        arguments.add(nonCOSNumber);

        // Method calls:
        instance.process(operator, arguments);

        // Assertions:
        // No exception is expected. Since the internal state (character spacing) cannot be verified
        // due to the null PDFStreamEngine and mocking restrictions, the assertion is that the method
        // completes without throwing an exception.
        // If an IOException were expected, it would be asserted here.
    }

    @Test
    public void testProcessWithCOSNumberLastArgumentAndNullEngine() throws Exception {
        // Setup:
        SetCharSpacing instance = new SetCharSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.23");
        arguments.add(cosNumber);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}