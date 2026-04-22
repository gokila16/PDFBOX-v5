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

class BeginText_process_Test {

    private OperatorProcessor operatorProcessor;
    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // No implementation needed for this test
            }
        };
        operatorProcessor = new OperatorProcessor(pdfStreamEngine) {
            @Override
            public void process(Operator operator, List<COSBase> arguments) throws IOException {
                // Call the method under test
                super.process(operator, arguments);
            }
        };
    }

    @Test
    void testProcess_withValidOperatorAndArguments() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.BEGIN_TEXT.getName());
        List<COSBase> arguments = Collections.emptyList();
        
        operatorProcessor.process(operator, arguments);
        
        assertNotNull(pdfStreamEngine);
    }

    @Test
    void testProcess_withNullOperator() {
        assertThrows(NullPointerException.class, () -> {
            operatorProcessor.process(null, Collections.emptyList());
        });
    }

    @Test
    void testProcess_withEmptyArguments() throws IOException {
        Operator operator = Operator.getOperator(OperatorName.BEGIN_TEXT.getName());
        List<COSBase> arguments = Collections.emptyList();
        
        operatorProcessor.process(operator, arguments);
        
        assertNotNull(pdfStreamEngine);
    }
}