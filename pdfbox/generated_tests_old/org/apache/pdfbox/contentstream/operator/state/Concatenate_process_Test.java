package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger; // Use COSInteger instead of COSNumber
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor; // Ensure this is the correct import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class Concatenate_process_Test {

    private OperatorProcessor operatorProcessor; // Assuming this is the class containing the process method

    @BeforeEach
    void setUp() {
        operatorProcessor = new OperatorProcessor(); // Initialize your operator processor
    }

    @Test
    void testProcess_InsufficientArguments_ThrowsIOException() {
        // Arrange
        Operator operator = new Operator("concat"); // Assuming this is a valid operator
        List<COSBase> arguments = Arrays.asList(new COSInteger(1), new COSInteger(0)); // Use COSInteger instead of COSNumber

        // Act & Assert
        assertThrows(IOException.class, () -> {
            operatorProcessor.process(operator, arguments);
        }, "Expected IOException to be thrown for insufficient arguments.");
    }
}