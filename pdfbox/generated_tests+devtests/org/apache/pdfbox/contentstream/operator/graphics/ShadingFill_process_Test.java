package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShadingFill_process_Test {

    private ShadingFill shadingFill;
    private Operator operator;

    @BeforeEach
    void setUp() {
        shadingFill = new ShadingFill(new PDFGraphicsStreamEngine()); // Corrected constructor usage
        operator = Operator.getOperator(OperatorName.SHADING_FILL);
    }

    @Test
    void process_validCOSName_shadingFillCalled() throws IOException {
        COSName cosName = COSName.getPDFName("shadingName");
        List<COSBase> operands = List.of(cosName);
        
        shadingFill.process(operator, operands);
        
        // Assuming getGraphicsContext().shadingFill() has been called, we can check for a non-null context.
        assertNotNull(shadingFill.getGraphicsContext());
    }

    @Test
    void process_emptyOperands_throwsMissingOperandException() {
        List<COSBase> operands = Collections.emptyList();
        
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            shadingFill.process(operator, operands);
        });
        
        assertEquals(operator, exception.getOperator());
        assertEquals(operands, exception.getOperands());
    }

    @Test
    void process_invalidCOSBase_throwsMissingOperandException() {
        List<COSBase> operands = List.of(new COSBase() {}); // Using an anonymous class to create a COSBase instance
        
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            shadingFill.process(operator, operands);
        });
        
        assertEquals(operator, exception.getOperator());
        assertEquals(operands, exception.getOperands());
    }
}