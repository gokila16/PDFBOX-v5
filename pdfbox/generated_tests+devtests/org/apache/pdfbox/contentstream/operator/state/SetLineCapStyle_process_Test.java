package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetLineCapStyle_process_Test {
    private SetLineCapStyle setLineCapStyle;
    private Operator operator;

    @BeforeEach
    void setUp() {
        setLineCapStyle = new SetLineCapStyle(new PDFStreamEngine());
        operator = Operator.getOperator(OperatorName.SETLINECAPSTYLE);
    }

    @Test
    void process_validLineCapStyle_setsLineCap() throws IOException {
        List<COSBase> arguments = List.of(COSNumber.get("1"));
        setLineCapStyle.process(operator, arguments);
        // Assuming getContext().getGraphicsState().getLineCap() is a public method to verify the line cap style
        assertEquals(1, setLineCapStyle.getContext().getGraphicsState().getLineCap());
    }

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        List<COSBase> arguments = Collections.emptyList();
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            setLineCapStyle.process(operator, arguments);
        });
        assertNotNull(exception);
    }

    @Test
    void process_invalidArgumentType_doesNotSetLineCap() throws IOException {
        List<COSBase> arguments = List.of((COSBase) null);
        setLineCapStyle.process(operator, arguments);
        // Assuming getContext().getGraphicsState().getLineCap() is a public method to verify the line cap style
        assertNotEquals(0, setLineCapStyle.getContext().getGraphicsState().getLineCap());
    }
}