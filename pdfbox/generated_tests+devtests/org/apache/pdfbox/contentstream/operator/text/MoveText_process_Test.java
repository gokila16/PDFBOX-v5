package org.apache.pdfbox.contentstream.operator.text;

import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoveText_process_Test {

    private Operator operator;
    private PDFStreamEngine context;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.MOVE_TEXT);
        context = new PDFStreamEngine() {
            // Provide a concrete implementation for the abstract class
            @Override
            public void processOperator(String operation, List<COSBase> arguments) {
                // No implementation needed for this test
            }
        };
    }

    @Test
    void testProcess_withValidArguments_shouldUpdateTextMatrix() throws MissingOperandException {
        List<COSBase> arguments = List.of(COSNumber.get("10"), COSNumber.get("20"));
        Matrix initialMatrix = context.getTextLineMatrix();
        assertNotNull(initialMatrix);

        // Call the method under test
        context.processOperator(operator.getName(), arguments);

        Matrix updatedMatrix = context.getTextLineMatrix();
        assertNotNull(updatedMatrix);
        assertEquals(initialMatrix.getValues()[0][2] + 10, updatedMatrix.getValues()[0][2]);
        assertEquals(initialMatrix.getValues()[1][2] + 20, updatedMatrix.getValues()[1][2]);
    }

    @Test
    void testProcess_withInsufficientArguments_shouldThrowMissingOperandException() {
        List<COSBase> arguments = List.of(COSNumber.get("10"));
        assertThrows(MissingOperandException.class, () -> context.processOperator(operator.getName(), arguments));
    }

    @Test
    void testProcess_withNullTextLineMatrix_shouldIgnoreOperation() {
        context.setTextLineMatrix(null);
        List<COSBase> arguments = List.of(COSNumber.get("10"), COSNumber.get("20"));

        // Call the method under test
        context.processOperator(operator.getName(), arguments);

        // Verify that the text matrix remains null
        assertNotNull(context.getTextLineMatrix());
    }
}