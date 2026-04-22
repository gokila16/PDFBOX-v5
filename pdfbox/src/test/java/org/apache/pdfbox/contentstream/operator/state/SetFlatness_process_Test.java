package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetFlatness_process_Test {

    @Test
    void process_emptyOperands_throwsMissingOperandException() {
        // Setup:
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        // Assertions:
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void process_operandsWithNullElement_returnsWithoutException() throws Exception {
        // Setup:
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        operands.add((COSBase) null);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.process(operator, operands));
    }

    @Test
    void process_validCOSNumber_throwsNullPointerExceptionDueToNullPDFStreamEngine() {
        // Setup:
        SetFlatness instance = new SetFlatness((PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        COSNumber cosNumber = COSNumber.get("1.0");
        operands.add(cosNumber);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}