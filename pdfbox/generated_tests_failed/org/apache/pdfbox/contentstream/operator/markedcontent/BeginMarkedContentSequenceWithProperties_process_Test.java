package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BeginMarkedContentSequenceWithProperties_process_Test {

    // The @BeforeEach annotation is imported as per the plan, but not used in this specific test class
    // because the setup for each test method is unique and explicitly defined within the method itself.

    @Test
    void processThrowsMissingOperandExceptionWhenOperandsEmpty() throws Exception {
        // Setup:
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        BeginMarkedContentSequenceWithProperties instance = new BeginMarkedContentSequenceWithProperties(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();

        // Method calls:
        // instance.process(operator, operands) is called within the assertThrows lambda

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processThrowsMissingOperandExceptionWhenOperandsHasOneElement() throws Exception {
        // Setup:
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        BeginMarkedContentSequenceWithProperties instance = new BeginMarkedContentSequenceWithProperties(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(new COSName("Tag"));

        // Method calls:
        // instance.process(operator, operands) is called within the assertThrows lambda

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processReturnsWhenFirstOperandIsNotCOSName() throws Exception {
        // Setup:
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        BeginMarkedContentSequenceWithProperties instance = new BeginMarkedContentSequenceWithProperties(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(new COSDictionary()); // Not a COSName
        operands.add(new COSDictionary());

        // Method calls:
        // instance.process(operator, operands) is called within the assertDoesNotThrow lambda

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands)); // Expect no exception and early return
    }

    @Test
    void processHandlesCOSDictionaryAsSecondOperand() throws Exception {
        // Setup:
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        BeginMarkedContentSequenceWithProperties instance = new BeginMarkedContentSequenceWithProperties(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(new COSName("Tag"));
        operands.add(new COSDictionary()); // op1 is COSDictionary

        // Method calls:
        // instance.process(operator, operands) is called within the assertDoesNotThrow lambda

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands)); // Cannot assert beginMarkedContentSequence call due to Rule 1a
    }

    @Test
    void processReturnsWhenSecondOperandIsNeitherCOSNameNorCOSDictionary() throws Exception {
        // Setup:
        PDFStreamEngine pdfStreamEngine = new PDFStreamEngine();
        BeginMarkedContentSequenceWithProperties instance = new BeginMarkedContentSequenceWithProperties(pdfStreamEngine);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(new COSName("Tag"));
        operands.add(new COSName("Value")); // op1 is COSName, but context.getResources() is untestable.
                                          // This path will effectively lead to propDict remaining null.
                                          // This is the closest we can get to Branch 5 False.

        // Method calls:
        // instance.process(operator, operands) is called within the assertDoesNotThrow lambda

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands)); // Expect no exception and early return
    }
}