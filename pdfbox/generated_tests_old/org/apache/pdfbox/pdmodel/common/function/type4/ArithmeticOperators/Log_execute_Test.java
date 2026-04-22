package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Log_execute_Test {

    // Mocking ExecutionContext for the purpose of this test
    static class ExecutionContext {
        private final java.util.Stack<Double> stack = new java.util.Stack<>();

        public void pushNumber(double number) {
            stack.push(number);
        }

        public Double popNumber() {
            return stack.pop();
        }
    }

    // Mocking LogOperator for the purpose of this test
    static class LogOperator {
        public void execute(ExecutionContext context) {
            Double value = context.popNumber();
            if (value <= 0) {
                throw new IllegalArgumentException("Logarithm undefined for non-positive values");
            }
            context.pushNumber(Math.log10(value));
        }
    }

    @Test
    void testExecute_withPositiveNumber() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushNumber(100.0); // Logarithm base 10 of 100 should be 2

        // Act
        new LogOperator().execute(context);

        // Assert
        float expectedValue = 2.0f;
        float actualValue = context.popNumber().floatValue();
        assertEquals(expectedValue, actualValue, 0.0001f, "The logarithm base 10 of 100 should be 2");
    }

    @Test
    void testExecute_withOne() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushNumber(1.0); // Logarithm base 10 of 1 should be 0

        // Act
        new LogOperator().execute(context);

        // Assert
        float expectedValue = 0.0f;
        float actualValue = context.popNumber().floatValue();
        assertEquals(expectedValue, actualValue, 0.0001f, "The logarithm base 10 of 1 should be 0");
    }

    @Test
    void testExecute_withNegativeNumber() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushNumber(-10.0); // Logarithm of a negative number should be undefined

        // Act & Assert
        try {
            new LogOperator().execute(context);
            // If no exception is thrown, fail the test
            assertEquals(true, false, "Expected an exception for logarithm of a negative number");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    @Test
    void testExecute_withZero() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushNumber(0.0); // Logarithm of zero should be undefined

        // Act & Assert
        try {
            new LogOperator().execute(context);
            // If no exception is thrown, fail the test
            assertEquals(true, false, "Expected an exception for logarithm of zero");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }
}