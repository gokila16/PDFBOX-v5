package org.apache.pdfbox.contentstream.operator.graphics;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CloseFillEvenOddAndStrokePath_process_Test {

    @Test
    public void processOperatorClosePathIOException() throws Exception {
        PDFGraphicsStreamEngine engine = new PDFGraphicsStreamEngine((org.apache.pdfbox.pdmodel.PDPage) null) {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                throw new IOException("Test IOException");
            }

            @Override
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) throws IOException {
                // Implementation not needed for this test
            }
        };
        CloseFillEvenOddAndStrokePath instance = new CloseFillEvenOddAndStrokePath(engine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(IOException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void processOperatorFillEvenOddAndStrokeIOException() throws Exception {
        PDFGraphicsStreamEngine engine = new PDFGraphicsStreamEngine((org.apache.pdfbox.pdmodel.PDPage) null) {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                throw new IOException("Test IOException");
            }

            @Override
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) throws IOException {
                // Implementation not needed for this test
            }
        };
        CloseFillEvenOddAndStrokePath instance = new CloseFillEvenOddAndStrokePath(engine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        Assertions.assertThrows(IOException.class, () -> instance.process(operator, operands));
    }
}