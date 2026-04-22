package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CloseFillNonZeroAndStrokePath_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        CloseFillNonZeroAndStrokePath instance = new CloseFillNonZeroAndStrokePath((PDFGraphicsStreamEngine)null);
        Operator operator = Operator.getOperator("test");
        List operands = new ArrayList<>();

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> {
            // Method calls
            instance.process(operator, operands);
        });
    }
}