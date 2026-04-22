package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LineTo_process_Test
{
    @Test
    @DisplayName("processThrowsMissingOperandExceptionWhenOperandsLessThanTwo")
    void processThrowsMissingOperandExceptionWhenOperandsLessThanTwo() throws Exception
    {
        // Setup:
        LineTo instance = new LineTo(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>(); // size is 0

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    @DisplayName("processReturnsEarlyWhenFirstOperandIsNotCOSNumber")
    void processReturnsEarlyWhenFirstOperandIsNotCOSNumber() throws Exception
    {
        // Setup:
        LineTo instance = new LineTo(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSBase nonNumberBase0 = new COSBase() {}; // Anonymous COSBase subclass
        COSNumber base1 = COSNumber.get("1.0");
        operands.add(nonNumberBase0);
        operands.add(base1);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    @DisplayName("processReturnsEarlyWhenSecondOperandIsNotCOSNumber")
    void processReturnsEarlyWhenSecondOperandIsNotCOSNumber() throws Exception
    {
        // Setup:
        LineTo instance = new LineTo(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSNumber base0 = COSNumber.get("1.0");
        COSBase nonNumberBase1 = new COSBase() {}; // Anonymous COSBase subclass
        operands.add(base0);
        operands.add(nonNumberBase1);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    @DisplayName("processThrowsNullPointerExceptionWhenGraphicsContextIsNullAndOperandsAreNumbers")
    void processThrowsNullPointerExceptionWhenGraphicsContextIsNullAndOperandsAreNumbers() throws Exception
    {
        // Setup:
        LineTo instance = new LineTo(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        COSNumber base0 = COSNumber.get("1.0");
        COSNumber base1 = COSNumber.get("2.0");
        operands.add(base0);
        operands.add(base1);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}