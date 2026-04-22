package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.contentstream.operator.graphics.ClosePath; // Added import for ClosePath

class ClosePath_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenGraphicsContextIsNull() throws Exception {
        // Setup
        ClosePath instance = new ClosePath((org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> operands = new ArrayList<>();

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> {
            // Method calls
            instance.process(operator, operands);
        });
    }
}