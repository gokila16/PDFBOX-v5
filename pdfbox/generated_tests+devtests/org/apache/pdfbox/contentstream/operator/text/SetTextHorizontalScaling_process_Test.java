package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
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

class SetTextHorizontalScaling_process_Test {

    private SetTextHorizontalScaling operatorProcessor;

    @BeforeEach
    void setUp() {
        operatorProcessor = new SetTextHorizontalScaling(new PDFStreamEngine());
    }

    @Test
    void process_shouldSetHorizontalScaling_whenCOSNumberIsProvided() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.SET_TEXT_HORIZONTAL_SCALING);
        COSNumber scaling = COSNumber.get("50");
        List<COSBase> arguments = List.of(scaling);

        operatorProcessor.process(operator, arguments);

        // Assuming getContext().getGraphicsState().getTextState().getHorizontalScaling() is accessible
        assertEquals(50f, operatorProcessor.getContext().getGraphicsState().getTextState().getHorizontalScaling());
    }

    @Test
    void process_shouldThrowMissingOperandException_whenArgumentsAreEmpty() {
        Operator operator = Operator.getOperator(OperatorName.SET_TEXT_HORIZONTAL_SCALING);
        List<COSBase> arguments = Collections.emptyList();

        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            operatorProcessor.process(operator, arguments);
        });

        assertNotNull(exception);
    }

    @Test
    void process_shouldNotChangeState_whenArgumentIsNotCOSNumber() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.SET_TEXT_HORIZONTAL_SCALING);
        COSBase nonNumber = new COSBase() {}; // Using an anonymous class to create a non-COSNumber instance
        List<COSBase> arguments = List.of(nonNumber);

        operatorProcessor.process(operator, arguments);

        // Assuming getContext().getGraphicsState().getTextState().getHorizontalScaling() is accessible
        assertEquals(0f, operatorProcessor.getContext().getGraphicsState().getTextState().getHorizontalScaling());
    }
}