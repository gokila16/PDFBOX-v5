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

class SetTextLeading_process_Test {

    private SetTextLeading setTextLeading;
    private Operator operator;

    @BeforeEach
    void setUp() {
        setTextLeading = new SetTextLeading();
        operator = Operator.getOperator(OperatorName.SET_TEXT_LEADING);
    }

    @Test
    void process_shouldSetLeading_whenCOSNumberIsProvided() throws IOException {
        COSNumber leading = COSNumber.get("12.0");
        List<COSBase> arguments = List.of(leading);
        
        setTextLeading.process(operator, arguments);
        
        // Assuming getContext().getGraphicsState().getTextState().getLeading() is accessible
        assertEquals(12.0f, setTextLeading.getContext().getGraphicsState().getTextState().getLeading());
    }

    @Test
    void process_shouldThrowMissingOperandException_whenArgumentsAreEmpty() {
        List<COSBase> arguments = Collections.emptyList();
        
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            setTextLeading.process(operator, arguments);
        });
        
        assertNotNull(exception);
    }

    @Test
    void process_shouldNotSetLeading_whenArgumentIsNotCOSNumber() throws IOException {
        COSBase nonNumber = new COSBase() {}; // Using an anonymous class to create a non-COSNumber instance
        List<COSBase> arguments = List.of(nonNumber);
        
        setTextLeading.process(operator, arguments);
        
        // Assuming leading is not set if the argument is not a COSNumber
        assertEquals(0.0f, setTextLeading.getContext().getGraphicsState().getTextState().getLeading());
    }
}