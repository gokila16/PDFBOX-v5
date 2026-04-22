package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assuming ExecutionContext and ArithmeticOperators are defined in the same package or imported correctly
class Round_execute_Test {

    private ExecutionContext executionContext;
    private ArithmeticOperators arithmeticOperators;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext(); // Ensure this class exists and has a default constructor
        arithmeticOperators = new ArithmeticOperators(); // Ensure this class exists and has a default constructor
    }

    @Test
    void testExecuteWithInteger() {
        // Arrange
        executionContext.pushNumber(5); // Push an integer onto the context stack

        // Act
        arithmeticOperators.execute(executionContext); // Ensure execute method exists

        // Assert
        assertEquals(5, executionContext.getStack().pop()); // Verify the result is the same integer
    }

    @Test
    void testExecuteWithPositiveFloat() {
        // Arrange
        executionContext.pushNumber(3.7); // Push a float onto the context stack

        // Act
        arithmeticOperators.execute(executionContext); // Ensure execute method exists

        // Assert
        assertEquals(4, executionContext.getStack().pop()); // Verify the result is rounded correctly
    }

    @Test
    void testExecuteWithNegativeFloat() {
        // Arrange
        executionContext.pushNumber(-2.3); // Push a negative float onto the context stack

        // Act
        arithmeticOperators.execute(executionContext); // Ensure execute method exists

        // Assert
        assertEquals(-2, executionContext.getStack().pop()); // Verify the result is rounded correctly
    }

    @Test
    void testExecuteWithZeroFloat() {
        // Arrange
        executionContext.pushNumber(0.0); // Push zero onto the context stack

        // Act
        arithmeticOperators.execute(executionContext); // Ensure execute method exists

        // Assert
        assertEquals(0, executionContext.getStack().pop()); // Verify the result is zero
    }
}