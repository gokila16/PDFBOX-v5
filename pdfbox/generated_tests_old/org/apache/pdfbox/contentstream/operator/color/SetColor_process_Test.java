package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSNumber;
import org.apache.pdfbox.pdmodel.common.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator; // Ensure this import is correct
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SetColor_process_Test {

    @Test
    void testProcessWithInsufficientArguments() {
        // Arrange
        SetColorOperator setColorOperator = new SetColorOperator();
        Operator operator = new Operator("SetColor");
        List<COSBase> insufficientColorComponents = Arrays.asList(new COSNumber(0.5f));

        // Act & Assert
        assertThrows(MissingOperandException.class, () -> {
            setColorOperator.process(operator, insufficientColorComponents);
        }, "Should throw MissingOperandException due to insufficient color components.");
    }

    @Test
    void testProcessWithInvalidColorComponents() {
        // Arrange
        SetColorOperator setColorOperator = new SetColorOperator();
        Operator operator = new Operator("SetColor");
        List<COSBase> invalidColorComponents = Arrays.asList(new COSBase[]{new COSNumber(0.5f), new COSBase()}); // Invalid type

        // Act & Assert
        assertThrows(Exception.class, () -> {
            setColorOperator.process(operator, invalidColorComponents);
        }, "Should throw an exception due to invalid color components.");
    }
}