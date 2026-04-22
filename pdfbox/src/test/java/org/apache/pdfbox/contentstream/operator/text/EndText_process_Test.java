package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EndText_process_Test {

    @Test
    void processWithNullContextThrowsNullPointerException() throws Exception {
        // Setup
        EndText instance = new EndText(/* PDFStreamEngine */null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}