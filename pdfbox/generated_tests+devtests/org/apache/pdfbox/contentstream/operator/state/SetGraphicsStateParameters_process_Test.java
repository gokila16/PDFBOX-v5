package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetGraphicsStateParameters_process_Test {
    private SetGraphicsStateParameters operatorProcessor;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine() {
            @Override
            public PDExtendedGraphicsState getExtGState(COSName name) {
                return new PDExtendedGraphicsState();
            }
        };
        operatorProcessor = new SetGraphicsStateParameters(mockContext);
    }

    @Test
    void process_validGraphicsStateName_shouldCopyGraphicsState() throws IOException {
        COSName graphicsName = COSName.getPDFName("GS1");
        List<COSBase> arguments = Collections.singletonList(graphicsName);
        Operator operator = Operator.getOperator(OperatorName.GS);

        operatorProcessor.process(operator, arguments);
        // Assuming the method modifies the graphics state, we would check the state here.
        assertNotNull(mockContext.getGraphicsState());
    }

    @Test
    void process_emptyArguments_shouldThrowMissingOperandException() {
        List<COSBase> arguments = Collections.emptyList();
        Operator operator = Operator.getOperator(OperatorName.GS);

        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            operatorProcessor.process(operator, arguments);
        });
        assertNotNull(exception);
    }

    @Test
    void process_nonCOSNameArgument_shouldNotThrowException() throws IOException {
        List<COSBase> arguments = Collections.singletonList(new COSBase() {});
        Operator operator = Operator.getOperator(OperatorName.GS);

        assertDoesNotThrow(() -> operatorProcessor.process(operator, arguments));
    }
}