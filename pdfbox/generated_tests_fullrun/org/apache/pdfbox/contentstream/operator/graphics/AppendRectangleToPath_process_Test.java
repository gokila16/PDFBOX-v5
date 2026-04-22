package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AppendRectangleToPath_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenTooFewOperands() throws Exception {
        // Setup:
        AppendRectangleToPath instance = new AppendRectangleToPath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));

        // Method calls & Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processReturnsEarlyWhenOperandsContainNonCOSNumber() throws Exception {
        // Setup:
        AppendRectangleToPath instance = new AppendRectangleToPath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(COSNumber.get("1"));
        operands.add(COSNumber.get("2"));
        operands.add(COSNumber.get("3"));
        COSString nonNumber = new COSString("not a number");
        operands.add(nonNumber);

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    void processThrowsNullPointerExceptionWhenGraphicsContextIsNull() throws Exception {
        // Setup:
        AppendRectangleToPath instance = new AppendRectangleToPath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        operands.add(COSNumber.get("10"));
        operands.add(COSNumber.get("20"));
        operands.add(COSNumber.get("30"));
        operands.add(COSNumber.get("40"));

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}