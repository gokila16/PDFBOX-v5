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
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.contentstream.operator.text.SetTextLeading; // Corrected: Changed import path to match the test's package

public class SetTextLeading_process_Test {

    @Test
    void process_throwsMissingOperandException_whenArgumentsIsEmpty() {
        // Setup:
        SetTextLeading instance = new SetTextLeading(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        // No additional method calls needed for arguments list as it's already empty

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, (Executable) () -> instance.process(operator, arguments));
    }

    @Test
    void process_returnsSilently_whenFirstArgumentIsNotCOSNumber() throws Exception {
        // Setup:
        SetTextLeading instance = new SetTextLeading(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls:
        arguments.add((COSBase) null);

        // Assertions:
        Assertions.assertDoesNotThrow((Executable) () -> instance.process(operator, arguments));
    }

    @Test
    void process_completesSuccessfully_whenFirstArgumentIsCOSNumber() throws Exception {
        // Setup:
        SetTextLeading instance = new SetTextLeading(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("12.34");

        // Method calls:
        arguments.add(cosNumber);

        // Assertions:
        Assertions.assertDoesNotThrow((Executable) () -> instance.process(operator, arguments));
    }
}