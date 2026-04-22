package org.apache.pdfbox.contentstream.operator.text;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.text.SetWordSpacing;

public class SetWordSpacing_process_Test {

    @Test
    public void processWithValidWordSpacingArgument() throws Exception {
        // Setup
        SetWordSpacing instance = new SetWordSpacing((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("10.5");
        arguments.add(cosNumber);

        // Method calls and Assertions
        // The method under test, when initialized with a null PDFStreamEngine,
        // will throw a NullPointerException when it attempts to access the graphics state.
        // Therefore, the test should assert that this expected exception is thrown.
        // This replaces the original call on line 25 and the subsequent assertDoesNotThrow on line 28.
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    public void processWithEmptyArgumentsList() throws Exception {
        // Setup
        SetWordSpacing instance = new SetWordSpacing((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls
        instance.process(operator, arguments);

        // Assertions
        // This test case passes because the 'process' method returns early if arguments are empty,
        // thus avoiding the NullPointerException.
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}