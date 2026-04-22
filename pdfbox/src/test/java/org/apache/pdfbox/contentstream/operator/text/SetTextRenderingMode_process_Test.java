package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetTextRenderingMode_process_Test {

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void process_firstArgumentIsNull_returnsEarly() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(null);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void process_cosNumberValueNegative_returnsEarly() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber negativeMode = COSNumber.get("-1");
        arguments.add(negativeMode);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void process_cosNumberValueTooLarge_returnsEarly() throws IOException {
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber largeMode = COSNumber.get("100");
        arguments.add(largeMode);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void process_validRenderingMode_throwsNullPointerExceptionDueToNullContext() {
        SetTextRenderingMode instance = new SetTextRenderingMode(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        COSNumber validMode = COSNumber.get("0");
        arguments.add(validMode);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}