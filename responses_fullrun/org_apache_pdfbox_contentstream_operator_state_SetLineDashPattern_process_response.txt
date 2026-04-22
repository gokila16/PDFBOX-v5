package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetLineDashPattern_process_Test {

    @Test
    void testMissingOperandExceptionEmptyArguments() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void testMissingOperandExceptionOneArgument() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray cosArray = new COSArray();
        arguments.add(cosArray);
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void testFirstArgumentNotCOSArray() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1");
        arguments.add(cosNumber);
        COSNumber cosNumber2 = COSNumber.get("2");
        arguments.add(cosNumber2);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void testSecondArgumentNotCOSNumber() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray cosArray = new COSArray();
        arguments.add(cosArray);
        COSArray cosArray2 = new COSArray(); // Not a COSNumber
        arguments.add(cosArray2);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void testEmptyDashArrayNPE() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray(); // Empty dash array
        arguments.add(dashArray);
        COSNumber dashPhase = COSNumber.get("0");
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void testDashArrayWithNonNumberElementNPE() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        COSNumber num1 = COSNumber.get("10");
        dashArray.add(num1);
        COSArray nonNumberElement = new COSArray(); // Non-number element
        dashArray.add(nonNumberElement);
        arguments.add(dashArray);
        COSNumber dashPhase = COSNumber.get("2");
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void testDashArrayWithNonZeroNumberNPE() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        COSNumber num1 = COSNumber.get("10"); // Non-zero number
        dashArray.add(num1);
        COSNumber num2 = COSNumber.get("0");
        dashArray.add(num2);
        arguments.add(dashArray);
        COSNumber dashPhase = COSNumber.get("2");
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void testDashArrayAllZerosNPE() throws IOException {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        COSNumber num1 = COSNumber.get("0");
        dashArray.add(num1);
        COSNumber num2 = COSNumber.get("0");
        dashArray.add(num2);
        arguments.add(dashArray);
        COSNumber dashPhase = COSNumber.get("2");
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}