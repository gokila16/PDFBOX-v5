package org.apache.pdfbox.contentstream.operator.state;

import java.util.List;
import java.io.IOException;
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

class Concatenate_process_Test {

    private OperatorProcessor operatorProcessor;
    private Operator operator;

    @BeforeEach
    void setUp() {
        operatorProcessor = new OperatorProcessor(new PDFStreamEngine()) {
            @Override
            public void process(Operator operator, List<COSBase> arguments) throws IOException {
                // Call the method under test
                Concatenate_process_Test.this.process(operator, arguments);
            }
        };
        operator = Operator.getOperator(OperatorName.CONCATENATE.getName());
    }

    @Test
    void testProcess_withValidArguments_shouldNotThrow() throws IOException {
        List<COSBase> arguments = List.of(
            COSNumber.get("1"), COSNumber.get("0"), COSNumber.get("0"),
            COSNumber.get("1"), COSNumber.get("0"), COSNumber.get("0")
        );
        assertDoesNotThrow(() -> operatorProcessor.process(operator, arguments));
    }

    @Test
    void testProcess_withInsufficientArguments_shouldThrowMissingOperandException() {
        List<COSBase> arguments = List.of(COSNumber.get("1"), COSNumber.get("0"));
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            operatorProcessor.process(operator, arguments);
        });
        assertNotNull(exception);
    }

    @Test
    void testProcess_withInvalidArgumentTypes_shouldNotThrow() throws IOException {
        List<COSBase> arguments = List.of(
            COSNumber.get("1"), COSNumber.get("0"), COSNumber.get("0"),
            COSNumber.get("1"), COSNumber.get("0"), new COSBase() // Invalid type
        );
        assertDoesNotThrow(() -> operatorProcessor.process(operator, arguments));
    }
}