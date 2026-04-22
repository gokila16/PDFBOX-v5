package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetLineJoinStyle_process_Test {
    private Operator operator;
    private List<COSBase> arguments;
    private SetLineJoinStyle setLineJoinStyle;

    @BeforeEach
    void setUp() {
        operator = Operator.getOperator(OperatorName.SET_LINE_JOIN_STYLE);
        arguments = new ArrayList<>();
        setLineJoinStyle = new SetLineJoinStyle(new PDFStreamEngine()); // Corrected constructor usage
    }

    @Test
    void testProcess_withValidLineJoinStyle() throws IOException {
        arguments.add(COSNumber.get("1")); // Valid line join style
        assertDoesNotThrow(() -> {
            setLineJoinStyle.process(operator, arguments);
        });
    }

    @Test
    void testProcess_withEmptyArguments() {
        assertThrows(MissingOperandException.class, () -> {
            setLineJoinStyle.process(operator, arguments);
        });
    }

    @Test
    void testProcess_withInvalidArgumentType() throws IOException {
        arguments.add(new COSBase() {}); // Invalid type
        assertDoesNotThrow(() -> {
            setLineJoinStyle.process(operator, arguments);
        });
    }
}