package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Assuming ExecutionContext and SqrtOperator are defined elsewhere in your project
class Sqrt_execute_Test {

    private ExecutionContext context;

    @BeforeEach
    void setUp() {
        context = new ExecutionContext();
    }

    @Test
    void testExecute_withPositiveNumber() {
        // Arrange
        float inputNumber = 16.0f;
        context.pushReal(inputNumber);

        // Act
        new SqrtOperator().execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(4.0f, result, "The square root of 16 should be 4.");
    }

    @Test
    void testExecute_withZero() {
        // Arrange
        float inputNumber = 0.0f;
        context.pushReal(inputNumber);

        // Act
        new SqrtOperator().execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(0.0f, result, "The square root of 0 should be 0.");
    }

    @Test
    void testExecute_withNegativeNumber() {
        // Arrange
        float inputNumber = -9.0f;
        context.pushReal(inputNumber);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new SqrtOperator().execute(context);
        });
        assertEquals("argument must be nonnegative", exception.getMessage());
    }
}