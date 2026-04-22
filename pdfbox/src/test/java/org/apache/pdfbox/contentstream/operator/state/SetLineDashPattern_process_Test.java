package org.apache.pdfbox.contentstream.operator.state;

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
    void missingOperandException_emptyArguments() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void missingOperandException_oneArgument() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber cosNum = COSNumber.get("1");
        arguments.add(cosNum);
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void firstArgumentNotCOSArray() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSNumber base0 = COSNumber.get("1");
        COSNumber base1 = COSNumber.get("2");
        arguments.add(base0);
        arguments.add(base1);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void secondArgumentNotCOSNumber() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray base0 = new COSArray();
        COSArray base1 = new COSArray(); // Not a COSNumber
        arguments.add(base0);
        arguments.add(base1);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, arguments));
    }

    @Test
    void emptyDashArray() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray(); // Empty dash array
        COSNumber dashPhase = COSNumber.get("0");
        arguments.add(dashArray);
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void dashArrayWithNonZeroNumber() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("1")); // Non-zero number
        dashArray.add(COSNumber.get("0"));
        COSNumber dashPhase = COSNumber.get("0");
        arguments.add(dashArray);
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void dashArrayWithAllZeros() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("0"));
        dashArray.add(COSNumber.get("0"));
        COSNumber dashPhase = COSNumber.get("0");
        arguments.add(dashArray);
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }

    @Test
    void dashArrayWithNonNumberElement() throws Exception {
        SetLineDashPattern instance = new SetLineDashPattern(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("0"));
        dashArray.add(new COSArray()); // Non-number element
        dashArray.add(COSNumber.get("1"));
        COSNumber dashPhase = COSNumber.get("0");
        arguments.add(dashArray);
        arguments.add(dashPhase);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}