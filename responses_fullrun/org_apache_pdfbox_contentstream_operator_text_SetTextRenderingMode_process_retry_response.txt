package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.text.SetTextRenderingMode;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextRenderingMode_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        // Setup:
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        
        // Method calls:
        // The call is wrapped in a lambda for assertThrows
        
        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_firstArgumentNotCOSNumber_returns() throws IOException {
        // Scenario: Verifies that calling process with a first argument that is a COSBase but not a COSNumber results in an early return.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup:
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSBase nonNumber = (COSBase) null; // Corrected: Use null as a COSBase that is not a COSNumber
        arguments.add(nonNumber);
        
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments)); // Asserts no exception is thrown, confirming early return.
    }

    @Test
    void process_cosNumberValueNegative_returns() throws IOException {
        // Scenario: Verifies that calling process with a COSNumber whose intValue is negative results in an early return.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (not-taken path), Branch 3 (taken path)
        // Setup:
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber negativeMode = COSNumber.get("-1");
        arguments.add(negativeMode);
        
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments)); // Asserts no exception is thrown, confirming early return.
    }

    @Test
    void process_cosNumberValueTooLarge_returns() throws IOException {
        // Scenario: Verifies that calling process with a COSNumber whose intValue is greater than or equal to RenderingMode.values().length results in an early return.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (not-taken path), Branch 3 (taken path)
        // Setup:
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber tooLargeMode = COSNumber.get(String.valueOf(RenderingMode.values().length + 1));
        arguments.add(tooLargeMode);
        
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments)); // Asserts no exception is thrown, confirming early return.
    }

    @Test
    void process_validRenderingMode_throwsNullPointerExceptionDueToNullContext() throws IOException { // Corrected: Added throws IOException
        // Scenario: Verifies that calling process with a valid COSNumber for rendering mode leads to a NullPointerException because the PDFStreamEngine context is null.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (not-taken path), Branch 3 (not-taken path), Branch 4 (taken path)
        // Setup:
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber validMode = COSNumber.get("0"); // Assuming 0 is a valid RenderingMode index
        arguments.add(validMode);
        
        // Method calls:
        // The call is wrapped in a lambda for assertThrows
        
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}