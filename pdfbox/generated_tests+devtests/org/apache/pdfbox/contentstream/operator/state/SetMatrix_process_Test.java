package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetMatrix_process_Test {
    private Operator operator;
    private List<COSBase> arguments;
    private PDFStreamEngine context;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.SET_MATRIX);
        context = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) {
                // Mock implementation for testing
            }
        };
    }

    @Test
    void testProcessWithValidArguments() throws MissingOperandException {
        arguments = List.of(COSNumber.get("1"), COSNumber.get("0"), COSNumber.get("0"),
                            COSNumber.get("1"), COSNumber.get("0"), COSNumber.get("0"));
        assertNotNull(arguments);
        context.processOperator(operator.getName(), arguments);
        // Additional assertions can be added to verify the state of context if needed
    }

    @Test
    void testProcessWithInsufficientArgumentsThrowsException() {
        arguments = List.of(COSNumber.get("1"), COSNumber.get("0"));
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            context.processOperator(operator.getName(), arguments);
        });
        assertEquals(operator, exception.getOperator());
        assertEquals(arguments, exception.getArguments());
    }

    @Test
    void testProcessWithNullArgumentsThrowsException() {
        arguments = (List<COSBase>) null;
        assertThrows(MissingOperandException.class, () -> {
            context.processOperator(operator.getName(), arguments);
        });
    }
}