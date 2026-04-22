package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetCharSpacing_process_Test {

    private SetCharSpacing setCharSpacing;
    private Operator operator;

    @BeforeEach
    void setUp() {
        setCharSpacing = new SetCharSpacing(new PDFStreamEngine());
        operator = Operator.getOperator(OperatorName.SETCHARSPACING);
    }

    @Test
    void process_validCOSNumber_setsCharacterSpacing() throws IOException {
        COSNumber cosNumber = COSNumber.get("10.0");
        List<COSBase> arguments = List.of(cosNumber);
        
        setCharSpacing.process(operator, arguments);
        
        // Assuming getContext().getGraphicsState().getTextState() returns a valid object
        assertNotNull(setCharSpacing.getContext().getGraphicsState().getTextState());
        assertEquals(10.0f, setCharSpacing.getContext().getGraphicsState().getTextState().getCharacterSpacing());
    }

    @Test
    void process_emptyArguments_throwsMissingOperandException() {
        List<COSBase> arguments = Collections.emptyList();
        
        assertThrows(MissingOperandException.class, () -> {
            setCharSpacing.process(operator, arguments);
        });
    }

    @Test
    void process_invalidArgumentType_doesNotThrow() throws IOException {
        List<COSBase> arguments = List.of(new COSBase() {}); // Using an anonymous class to create a non-COSNumber argument
        
        setCharSpacing.process(operator, arguments);
        
        // No exception should be thrown, and we can check that the state remains unchanged
        assertNotNull(setCharSpacing.getContext().getGraphicsState().getTextState());
    }
}