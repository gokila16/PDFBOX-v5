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

public class SetTextLeading_process_Test {

    // 1. processThrowsMissingOperandExceptionWhenArgumentsAreEmpty
    // Scenario: Verifies that MissingOperandException is thrown when the arguments list is empty.
    // Covers branches: Branch 1 (true)
    @Test
    void processThrowsMissingOperandExceptionWhenArgumentsAreEmpty() throws Exception {
        // Setup:
        SetTextLeading instance = new SetTextLeading(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions:
        // Method calls: instance.process(operator, arguments)
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    // 2. processReturnsWhenFirstArgumentIsNotCOSNumber
    // Scenario: Verifies that the method returns without throwing an exception when the arguments list
    // is not empty but the first element is not a COSNumber.
    // Covers branches: Branch 1 (false), Branch 2 (true)
    @Test
    void processReturnsWhenFirstArgumentIsNotCOSNumber() throws Exception {
        // Setup:
        SetTextLeading instance = new SetTextLeading(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSBase nonNumberBase = new COSBase() {};
        arguments.add(nonNumberBase);

        // Assertions:
        // Method calls: instance.process(operator, arguments)
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    // 3. processThrowsNullPointerExceptionWhenPDFStreamEngineIsNullAndArgumentIsCOSNumber
    // Scenario: Verifies that a NullPointerException is thrown when the PDFStreamEngine
    // (passed as null to the constructor) is accessed, which occurs when the first argument is a COSNumber.
    // Covers branches: Branch 1 (false), Branch 2 (false)
    @Test
    void processThrowsNullPointerExceptionWhenPDFStreamEngineIsNullAndArgumentIsCOSNumber() throws Exception {
        // Setup:
        SetTextLeading instance = new SetTextLeading(null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("10.5");
        arguments.add(cosNumber);

        // Assertions:
        // Method calls: instance.process(operator, arguments)
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}