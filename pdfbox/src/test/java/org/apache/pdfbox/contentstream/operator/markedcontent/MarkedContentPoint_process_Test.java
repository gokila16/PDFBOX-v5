package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MarkedContentPoint_process_Test {

    @Test
    void processThrowsMissingOperandExceptionWhenOperandsEmpty() throws Exception {
        MarkedContentPoint instance = new MarkedContentPoint(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        Assertions.assertThrows(MissingOperandException.class, () -> instance.process(operator, operands));
    }
}