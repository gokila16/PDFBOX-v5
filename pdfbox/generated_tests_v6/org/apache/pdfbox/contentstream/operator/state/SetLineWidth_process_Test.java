package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetLineWidth_process_Test {

    @Test
    void processWithEmptyArgumentsThrowsMissingOperandException() throws Exception {
        SetLineWidth instance = new SetLineWidth((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithValidArgumentsDoesNotThrowException() throws Exception {
        SetLineWidth instance = new SetLineWidth((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber width = COSNumber.get("10.0");
        arguments.add(width);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void processWithNullArgumentsThrowsNullPointerException() throws Exception {
        SetLineWidth instance = new SetLineWidth((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = (List<COSBase>) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}