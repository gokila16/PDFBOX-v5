package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetFlatness_process_Test {

    @Test
    public void testMissingOperandExceptionThrown() throws Exception {
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void testReturnOnInvalidOperandType() throws Exception {
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add(new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException {
                // No operation
            }
        });
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    public void testSetFlatnessWithValidOperands() throws IOException {
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        COSNumber number = COSNumber.get("1.0");
        operands.add(number);
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
        // TODO: Verify that getContext().getGraphicsState().setFlatness() is called with the correct value
    }
}