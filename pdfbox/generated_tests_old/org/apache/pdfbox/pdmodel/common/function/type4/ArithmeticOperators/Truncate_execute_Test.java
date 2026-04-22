package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Assuming ExecutionContext and ArithmeticOperators are defined in the same package
class Truncate_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext();
    }

    @Test
    void testExecuteWithInteger() {
        // Arrange
        executionContext.pushNumber(42); // Push an integer onto the context stack
        ArithmeticOperators arithmeticOperators = new ArithmeticOperators();

        // Act
        arithmeticOperators.execute(executionContext);

        // Assert
        assertEquals(42, executionContext.popNumber()); // Verify that the integer is returned correctly
    }

    @Test
    void testExecuteWithFloat() {
        // Arrange
        executionContext.pushNumber(42.99f); // Push a float onto the context stack
        ArithmeticOperators arithmeticOperators = new ArithmeticOperators();

        // Act
        arithmeticOperators.execute(executionContext);

        // Assert
        assertEquals(42, executionContext.popNumber()); // Verify that the float is truncated to an integer
    }

    @Test
    void testExecuteWithNegativeFloat() {
        // Arrange
        executionContext.pushNumber(-42.99f); // Push a negative float onto the context stack
        ArithmeticOperators arithmeticOperators = new ArithmeticOperators();

        // Act
        arithmeticOperators.execute(executionContext);

        // Assert
        assertEquals(-42, executionContext.popNumber()); // Verify that the negative float is truncated correctly
    }

    // Simplest possible test that compiles
    @Test
    void testExecuteWithZero() {
        // Arrange
        executionContext.pushNumber(0.0f); // Push zero onto the context stack
        ArithmeticOperators arithmeticOperators = new ArithmeticOperators();

        // Act
        arithmeticOperators.execute(executionContext);

        // Assert
        assertEquals(0, executionContext.popNumber()); // Verify that zero is returned correctly
    }
}