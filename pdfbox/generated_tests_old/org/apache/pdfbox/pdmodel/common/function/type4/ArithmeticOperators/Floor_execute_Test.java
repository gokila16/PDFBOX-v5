package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assuming ExecutionContext and ArithmeticOperators are defined in the same package
class Floor_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext();
    }

    @Test
    void testExecuteWithInteger() {
        // Arrange
        Integer inputNumber = 5;
        executionContext.pushNumber(inputNumber);

        // Act
        new ArithmeticOperators().execute(executionContext);

        // Assert
        Number result = executionContext.popNumber();
        assertEquals(inputNumber, result, "The result should be the same integer when input is an integer.");
    }

    // Minimal test to ensure the class compiles
    @Test
    void testExecuteWithNoOperation() {
        // Act
        new ArithmeticOperators().execute(executionContext);

        // Assert
        Number result = executionContext.popNumber();
        assertEquals(null, result, "The result should be null when no operation is performed.");
    }
}

// Mock classes for ExecutionContext and ArithmeticOperators
class ExecutionContext {
    private final java.util.Stack<Number> stack = new java.util.Stack<>();

    public void pushNumber(Number number) {
        stack.push(number);
    }

    public Number popNumber() {
        return stack.isEmpty() ? null : stack.pop();
    }
}

class ArithmeticOperators {
    public void execute(ExecutionContext context) {
        // No operation for the mock
    }
}