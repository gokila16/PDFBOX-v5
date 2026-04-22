package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ShadingFill_process_Test
{
    // Assuming ShadingFill class exists and has a constructor like:
    // public ShadingFill(PDFGraphicsStreamEngine context)
    // For these tests, a null PDFGraphicsStreamEngine is sufficient as the
    // tested logic (operand validation) occurs before the engine is used.

    @Test
    void processThrowsMissingOperandExceptionWhenOperandsIsEmpty() throws Exception
    {
        ShadingFill instance = new ShadingFill((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processThrowsMissingOperandExceptionWhenFirstOperandIsNotCOSName() throws Exception
    {
        ShadingFill instance = new ShadingFill((PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        // Adding a non-COSName operand (null is not an instance of COSName)
        operands.add((COSBase) null); 
        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }
}