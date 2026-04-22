package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assuming Ceiling and ExecutionContext are defined in the appropriate package
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; // Adjust the import if necessary
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Assuming this is the correct import for Operators

class Ceiling_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    void setUp() {
        // Assuming the ExecutionContext requires an Operators instance
        executionContext = new ExecutionContext(new Operators());
    }

    @Test
    void testExecuteWithInteger() {
        // Arrange
        Integer inputNumber = 5;
        executionContext.pushNumber(inputNumber);
        Ceiling ceilingOperator = new Ceiling();

        // Act
        ceilingOperator.execute(executionContext);

        // Assert
        Number result = executionContext.popNumber();
        assertEquals(inputNumber, result, "The result should be the same integer when input is an integer.");
    }

    @Test
    void testExecuteWithPositiveFloat() {
        // Arrange
        Float inputNumber = 3.7f;
        executionContext.pushNumber(inputNumber);
        Ceiling ceilingOperator = new Ceiling();

        // Act
        ceilingOperator.execute(executionContext);

        // Assert
        Number result = executionContext.popNumber();
        assertEquals(4.0f, result, "The result should be the ceiling of the positive float.");
    }

    @Test
    void testExecuteWithNegativeFloat() {
        // Arrange
        Float inputNumber = -2.3f;
        executionContext.pushNumber(inputNumber);
        Ceiling ceilingOperator = new Ceiling();

        // Act
        ceilingOperator.execute(executionContext);

        // Assert
        Number result = executionContext.popNumber();
        assertEquals(-2.0f, result, "The result should be the ceiling of the negative float.");
    }

    // Additional test cases can be added here for edge cases, such as NaN or other types if necessary.
}