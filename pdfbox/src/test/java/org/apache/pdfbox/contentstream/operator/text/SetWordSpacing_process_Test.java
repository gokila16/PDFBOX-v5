package org.apache.pdfbox.contentstream.operator.text;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.PDFStreamEngine; // Added for compilation of SetWordSpacing constructor

public class SetWordSpacing_process_Test {

    @Test
    void processWithEmptyArguments() throws Exception {
        // Scenario: Verifies that the method returns early when the arguments list is empty.
        // Covers branches: Branch 1
        // Setup:
        SetWordSpacing instance = new SetWordSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        // Method calls:
        instance.process(operator, arguments);
        // Assertions:
        // No exception is thrown. (Implicitly asserted by the test passing without an exception)
    }

    @Test
    void processWithNullFirstArgument() throws Exception {
        // Scenario: Verifies that the method returns early when the first argument in the list is null, as null is not an instance of COSNumber.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        SetWordSpacing instance = new SetWordSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add((COSBase) null);
        // Method calls:
        instance.process(operator, arguments);
        // Assertions:
        // No exception is thrown. (Implicitly asserted by the test passing without an exception)
    }

    @Test
    void processWithCOSNumberFirstArgument() throws Exception {
        // Scenario: Verifies that the method attempts to set word spacing when the first argument is a COSNumber, leading to a NullPointerException due to the null PDFStreamEngine context.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        SetWordSpacing instance = new SetWordSpacing(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("10.5");
        arguments.add(cosNumber);
        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}