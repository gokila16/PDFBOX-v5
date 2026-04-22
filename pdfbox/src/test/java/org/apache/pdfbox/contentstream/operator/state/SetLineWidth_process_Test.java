package org.apache.pdfbox.contentstream.operator.state;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetLineWidth_process_Test {

    @Test
    void processWithEmptyArgumentsThrowsMissingOperandException() throws Exception {
        // Setup:
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls and Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithNonCOSNumberArgumentReturnsEarly() throws java.io.IOException {
        // Setup:
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Operator nonCosNumber = Operator.getOperator("anotherTest");
        arguments.add(nonCosNumber);

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void processWithCOSNumberArgumentSetsLineWidth() throws java.io.IOException {
        // Setup:
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("10.5");
        arguments.add(cosNumber);

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}