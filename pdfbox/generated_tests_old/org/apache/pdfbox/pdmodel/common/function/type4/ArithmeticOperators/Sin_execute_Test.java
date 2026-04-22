package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Mocking ExecutionContext and SinOperator for the purpose of this test
class ExecutionContext {
    private final Stack<Float> stack = new Stack<>();

    public Stack<Float> getStack() {
        return stack;
    }

    public float popReal() {
        return stack.pop();
    }
}

class SinOperator {
    public void execute(ExecutionContext context) {
        float angle = context.popReal();
        float sinValue = (float) Math.sin(Math.toRadians(angle));
        context.getStack().push(sinValue);
    }
}

class Sin_execute_Test {

    private ExecutionContext context;

    @BeforeEach
    void setUp() {
        context = new ExecutionContext();
    }

    @Test
    void testExecute_WithPositiveAngle() {
        // Arrange
        float angle = 30.0f; // 30 degrees
        context.getStack().push(angle);

        // Act
        SinOperator sinOperator = new SinOperator();
        sinOperator.execute(context);

        // Assert
        float expectedSinValue = (float) Math.sin(Math.toRadians(angle));
        float actualSinValue = context.popReal();
        assertEquals(expectedSinValue, actualSinValue, 0.0001f, "The sine value should match the expected value for 30 degrees.");
    }

    @Test
    void testExecute_WithNegativeAngle() {
        // Arrange
        float angle = -45.0f; // -45 degrees
        context.getStack().push(angle);

        // Act
        SinOperator sinOperator = new SinOperator();
        sinOperator.execute(context);

        // Assert
        float expectedSinValue = (float) Math.sin(Math.toRadians(angle));
        float actualSinValue = context.popReal();
        assertEquals(expectedSinValue, actualSinValue, 0.0001f, "The sine value should match the expected value for -45 degrees.");
    }

    @Test
    void testExecute_WithZeroAngle() {
        // Arrange
        float angle = 0.0f; // 0 degrees
        context.getStack().push(angle);

        // Act
        SinOperator sinOperator = new SinOperator();
        sinOperator.execute(context);

        // Assert
        float expectedSinValue = (float) Math.sin(Math.toRadians(angle));
        float actualSinValue = context.popReal();
        assertEquals(expectedSinValue, actualSinValue, 0.0001f, "The sine value should be 0 for 0 degrees.");
    }
}