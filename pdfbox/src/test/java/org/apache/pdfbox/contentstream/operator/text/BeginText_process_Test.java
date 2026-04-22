package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BeginText_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        BeginText instance = new BeginText(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}