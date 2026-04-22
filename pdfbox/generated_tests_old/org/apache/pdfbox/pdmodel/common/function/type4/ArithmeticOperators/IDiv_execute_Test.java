package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Assuming IDiv and ExecutionContext are part of the same package or accessible
class IDiv_execute_Test {

    @Test
    void testExecute_PerformsDivisionCorrectly() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushInt(10); // num1
        context.pushInt(2);  // num2

        // Act
        new IDiv().execute(context); // Assuming IDiv is the class containing the execute method

        // Assert
        assertEquals(5, context.popInt(), "The result of 10 divided by 2 should be 5.");
    }

    @Test
    void testExecute_DivisionByZeroThrowsException() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushInt(10); // num1
        context.pushInt(0);  // num2 (division by zero)

        // Act & Assert
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            new IDiv().execute(context);
        });

        assertEquals("/ by zero", exception.getMessage());
    }

    @Test
    void testExecute_NegativeDivision() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushInt(-10); // num1
        context.pushInt(2);   // num2

        // Act
        new IDiv().execute(context); // Assuming IDiv is the class containing the execute method

        // Assert
        assertEquals(-5, context.popInt(), "The result of -10 divided by 2 should be -5.");
    }

    @Test
    void testExecute_DivisionWithNegativeDivisor() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushInt(10); // num1
        context.pushInt(-2); // num2

        // Act
        new IDiv().execute(context); // Assuming IDiv is the class containing the execute method

        // Assert
        assertEquals(-5, context.popInt(), "The result of 10 divided by -2 should be -5.");
    }
}