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

public class SetLineMiterLimit_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        SetLineMiterLimit instance = new SetLineMiterLimit(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_nullArgument_returnsEarly() throws IOException {
        SetLineMiterLimit instance = new SetLineMiterLimit(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSBase nullBase = null;
        arguments.add(nullBase);
        instance.process(operator, arguments);
        // No exception is thrown, implying an early return as per the test plan.
    }

    @Test
    void process_validCOSNumberArgument_throwsNullPointerException() throws IOException {
        SetLineMiterLimit instance = new SetLineMiterLimit(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber miterLimit = COSNumber.get("10.0");
        arguments.add(miterLimit);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}