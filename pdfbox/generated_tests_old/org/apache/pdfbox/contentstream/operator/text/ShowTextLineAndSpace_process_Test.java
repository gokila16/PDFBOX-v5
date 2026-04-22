package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSNumber;
import org.apache.pdfbox.pdmodel.common.COSString;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.common.MissingOperandException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShowTextLineAndSpace_process_Test {

    private ShowTextLineAndSpace operator;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        operator = new ShowTextLineAndSpace(new PDFStreamEngine() {
            @Override
            public void processOperator(String operatorName, List<COSBase> arguments) throws IOException {
                // Mock implementation for testing
                assertNotNull(arguments);
                assertFalse(arguments.isEmpty());
            }
        });
    }

    @Test
    void testProcess_WithValidArguments_ShouldProcessSuccessfully() throws IOException {
        // Arrange
        Operator mockOperator = new Operator(OperatorName.SHOW_TEXT); // Use a valid operator name
        List<COSBase> arguments = Arrays.asList(
                new COSNumber(10), // word spacing
                new COSNumber(5),  // character spacing
                new COSString("Hello World") // text to show
        );

        // Act
        operator.process(mockOperator, arguments);

        // Assert
        // Since we are using a mock context, we can verify that the correct methods were called
        // This is done in the mockContext's processOperator method
    }

    @Test
    void testProcess_WithInsufficientArguments_ShouldThrowMissingOperandException() {
        // Arrange
        Operator mockOperator = new Operator(OperatorName.SHOW_TEXT); // Use a valid operator name
        List<COSBase> insufficientArguments = Arrays.asList(
                new COSNumber(10) // only one argument provided
        );

        // Act & Assert
        Exception exception = assertThrows(MissingOperandException.class, () -> {
            operator.process(mockOperator, insufficientArguments);
        });

        String expectedMessage = "Missing operands for operator: " + mockOperator.getName();
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }
}