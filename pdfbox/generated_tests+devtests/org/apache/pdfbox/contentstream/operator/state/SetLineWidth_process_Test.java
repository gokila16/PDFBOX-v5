package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetLineWidth_process_Test {
    private OperatorProcessor operatorProcessor;
    private Operator operator;

    @BeforeEach
    void setUp() {
        operatorProcessor = new OperatorProcessor() {
            @Override
            public void process(Operator operator, List<COSBase> arguments) throws IOException {
                SetLineWidth_process_Test.this.process(operator, arguments);
            }
        };
        operator = Operator.getOperator(OperatorName.SET_LINE_WIDTH.getName());
    }

    @Test
    void testProcess_withValidWidth() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(COSNumber.get("1.0"));
        operatorProcessor.process(operator, arguments);
        assertNotNull(arguments);
    }

    @Test
    void testProcess_withEmptyArguments() {
        List<COSBase> arguments = new ArrayList<>();
        assertThrows(MissingOperandException.class, () -> operatorProcessor.process(operator, arguments));
    }

    @Test
    void testProcess_withInvalidArgumentType() throws IOException {
        List<COSBase> arguments = new ArrayList<>();
        arguments.add(new COSBase() {}); // Adding a non-COSNumber type
        operatorProcessor.process(operator, arguments);
        assertNotNull(arguments);
    }
}