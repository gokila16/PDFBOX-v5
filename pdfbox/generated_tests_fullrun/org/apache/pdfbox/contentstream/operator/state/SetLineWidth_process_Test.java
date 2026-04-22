package org.apache.pdfbox.contentstream.operator.state;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;

public class SetLineWidth_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_argumentsWithNullElement_returnsEarly() throws IOException {
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        arguments.add(null);
        // The method is expected to return without throwing an exception.
        // No explicit assertion needed beyond the method completing successfully.
        // This implicitly verifies that checkArrayTypesClass returns false for null,
        // triggering the early return.
        instance.process(operator, arguments);
    }

    @Test
    void process_validNumberArgument_throwsNullPointerException() throws IOException {
        SetLineWidth instance = new SetLineWidth(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber width = COSNumber.get("10.5");
        arguments.add(width);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}