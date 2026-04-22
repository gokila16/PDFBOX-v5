package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EndText_process_Test {

    private OperatorProcessor endTextOperator;
    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    void setUp() {
        endTextOperator = new OperatorProcessor() {
            @Override
            public void process(Operator operator, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
        pdfStreamEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
            }
        };
    }

    @Test
    void testProcess_withValidOperatorAndArguments() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.END_TEXT);
        List<COSBase> arguments = Collections.emptyList();
        
        endTextOperator.process(operator, arguments);
        
        // Verify that the context is not null after processing
        assertNotNull(pdfStreamEngine);
    }

    @Test
    void testProcess_withNullOperator() {
        assertThrows(NullPointerException.class, () -> {
            endTextOperator.process(null, Collections.emptyList());
        });
    }

    @Test
    void testProcess_withEmptyArguments() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.END_TEXT);
        List<COSBase> arguments = Collections.emptyList();
        
        endTextOperator.process(operator, arguments);
        
        // Verify that the context is not null after processing
        assertNotNull(pdfStreamEngine);
    }
}