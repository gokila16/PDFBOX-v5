package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.operator.graphics.CloseFillNonZeroAndStrokePath; // Fix: Added missing import for the class under test

public class CloseFillNonZeroAndStrokePath_process_Test
{
    @Test
    void processWithNullGraphicsStreamEngineAndEmptyOperandsThrowsNPE() throws Exception
    {
        CloseFillNonZeroAndStrokePath instance = new CloseFillNonZeroAndStrokePath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }

    @Test
    void processWithNullGraphicsStreamEngineAndNullOperandsThrowsNPE() throws Exception
    {
        CloseFillNonZeroAndStrokePath instance = new CloseFillNonZeroAndStrokePath(/* PDFGraphicsStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List operands = (List) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, operands));
    }
}