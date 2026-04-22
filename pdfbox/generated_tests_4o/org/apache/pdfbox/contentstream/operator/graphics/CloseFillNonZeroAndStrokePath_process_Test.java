package org.apache.pdfbox.contentstream.operator.graphics;

import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CloseFillNonZeroAndStrokePath_process_Test {

    @Test
    public void processOperatorClosePathThrowsIOException() throws Exception {
        PDFGraphicsStreamEngine context = new PDFGraphicsStreamEngine(null) {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                throw new IOException("Simulated IOException");
            }

            @Override
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) throws IOException {
                // No implementation needed for this test
            }
        };
        CloseFillNonZeroAndStrokePath instance = new CloseFillNonZeroAndStrokePath(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        assertThrows(IOException.class, () -> instance.process(operator, operands));
    }

    @Test
    public void processOperatorFillNonZeroAndStrokeThrowsIOException() throws Exception {
        PDFGraphicsStreamEngine context = new PDFGraphicsStreamEngine(null) {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                throw new IOException("Simulated IOException");
            }

            @Override
            public void shadingFill(org.apache.pdfbox.cos.COSName shadingName) throws IOException {
                // No implementation needed for this test
            }
        };
        CloseFillNonZeroAndStrokePath instance = new CloseFillNonZeroAndStrokePath(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();
        assertThrows(IOException.class, () -> instance.process(operator, operands));
    }
}