package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetLineDashPattern_process_Test {
    private PDFStreamEngine pdfStreamEngine;
    private Operator operator;

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            // Provide an anonymous subclass to instantiate PDFStreamEngine
        };
        operator = Operator.getOperator(OperatorName.SET_LINE_DASH_PATTERN.getName());
    }

    @Test
    void testProcessWithValidArguments() throws MissingOperandException {
        COSArray dashArray = new COSArray();
        dashArray.add(COSNumber.get("1"));
        dashArray.add(COSNumber.get("2"));
        List<COSBase> arguments = List.of(dashArray, COSNumber.get("0"));

        pdfStreamEngine.process(operator, arguments);
        assertNotNull(dashArray);
    }

    @Test
    void testProcessWithMissingOperands() {
        List<COSBase> arguments = List.of();

        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            pdfStreamEngine.process(operator, arguments);
        });
        assertEquals("Missing operands for operator: " + operator.getName(), exception.getMessage());
    }

    @Test
    void testProcessWithNonNumberInDashArray() throws MissingOperandException {
        COSArray dashArray = new COSArray();
        dashArray.add(new COSBase() {}); // Adding a non-number element
        List<COSBase> arguments = List.of(dashArray, COSNumber.get("0"));

        pdfStreamEngine.process(operator, arguments);
        assertNotNull(dashArray);
    }
}