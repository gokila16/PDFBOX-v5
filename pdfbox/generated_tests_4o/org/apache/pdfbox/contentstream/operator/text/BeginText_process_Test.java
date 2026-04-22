package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BeginText_process_Test {

    @Test
    public void processHandlesIOException() throws Exception {
        PDFStreamEngine mockEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Simulate IOException for testing
                throw new IOException("Simulated IOException");
            }
        };
        BeginText instance = new BeginText(mockEngine);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();
        Assertions.assertThrows(IOException.class, () -> instance.process(operator, arguments));
    }
}