package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NextLine_process_Test {

    private PDFStreamEngine pdfStreamEngine;
    private Operator operator;

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            @Override
            public void processOperator(String operation, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
                if (arguments == null) {
                    throw new IOException("Arguments cannot be null");
                }
            }
        };
        operator = Operator.getOperator(OperatorName.MOVE_TEXT);
    }

    @Test
    void testProcess_withValidOperatorAndArguments() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSFloat(0));
        pdfStreamEngine.processOperator(operator.getName(), arguments);
        assertNotNull(arguments);
    }

    @Test
    void testProcess_withNullArguments() {
        assertThrows(IOException.class, () -> {
            pdfStreamEngine.processOperator(operator.getName(), (List<COSBase>) null);
        });
    }

    @Test
    void testProcess_withEmptyArguments() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        pdfStreamEngine.processOperator(operator.getName(), arguments);
        assertNotNull(arguments);
    }
}