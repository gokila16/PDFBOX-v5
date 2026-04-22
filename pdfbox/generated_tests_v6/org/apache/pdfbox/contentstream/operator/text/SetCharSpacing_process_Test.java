package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.text.SetCharSpacing;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetCharSpacing_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        SetCharSpacing instance = new SetCharSpacing((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_lastArgumentIsNull_doesNotThrowException() throws Exception {
        SetCharSpacing instance = new SetCharSpacing((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add((COSBase) null);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }
}