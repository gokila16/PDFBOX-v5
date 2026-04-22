package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetFlatness_process_Test {
    private Operator operator;
    private SetFlatness setFlatness;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.SET_FLATNESS.getName());
        setFlatness = new SetFlatness(new PDFStreamEngine()); // Assuming PDFStreamEngine is needed
    }

    @Test
    void process_validOperand_setsFlatness() throws IOException {
        COSNumber operand = COSNumber.get("1.0");
        List<COSBase> operands = List.of(operand);
        
        setFlatness.process(operator, operands);
        
        // Assuming getContext().getGraphicsState().getFlatness() is accessible for verification
        assertEquals(1.0f, setFlatness.getContext().getGraphicsState().getFlatness());
    }

    @Test
    void process_emptyOperands_throwsMissingOperandException() {
        List<COSBase> operands = Collections.emptyList();
        
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            setFlatness.process(operator, operands);
        });
        
        assertNotNull(exception);
    }

    @Test
    void process_invalidOperandType_doesNotSetFlatness() throws IOException {
        COSBase invalidOperand = new COSBase() {}; // Using an anonymous class to create an invalid operand
        List<COSBase> operands = List.of(invalidOperand);
        
        setFlatness.process(operator, operands);
        
        // Assuming getContext().getGraphicsState().getFlatness() is accessible for verification
        assertNotEquals(1.0f, setFlatness.getContext().getGraphicsState().getFlatness());
    }
}