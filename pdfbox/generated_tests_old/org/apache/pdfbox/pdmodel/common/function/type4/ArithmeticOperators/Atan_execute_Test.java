package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Stack; // Importing the Stack class

class ExecutionContext { // Renamed to avoid clash
    private final Stack<Float> stack = new Stack<>();

    public void pushReal(float value) {
        stack.push(value);
    }

    public float popReal() {
        return stack.pop();
    }

    public Stack<Float> getStack() {
        return stack;
    }
}

class Atan {
    public void execute(ExecutionContext context) { // Updated parameter type
        float den = context.popReal();
        float num = context.popReal();
        float atan = (float) Math.atan2(num, den);
        atan = (float) Math.toDegrees(atan) % 360;
        if (atan < 0) {
            atan = atan + 360;
        }
        context.getStack().push(atan);
    }
}

public class Atan_execute_Test {

    @Test
    public void testExecute_withPositiveValues() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushReal(1.0f); // den
        context.pushReal(1.0f); // num
        Atan atanOperator = new Atan();

        // Act
        atanOperator.execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(45.0f, result, 0.001f, "The atan2 of (1, 1) should be 45 degrees.");
    }

    @Test
    public void testExecute_withNegativeValues() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushReal(-1.0f); // den
        context.pushReal(-1.0f); // num
        Atan atanOperator = new Atan();

        // Act
        atanOperator.execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(225.0f, result, 0.001f, "The atan2 of (-1, -1) should be 225 degrees.");
    }

    @Test
    public void testExecute_withMixedValues() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushReal(1.0f); // den
        context.pushReal(-1.0f); // num
        Atan atanOperator = new Atan();

        // Act
        atanOperator.execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(315.0f, result, 0.001f, "The atan2 of (-1, 1) should be 315 degrees.");
    }

    @Test
    public void testExecute_withZeroDenominator() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.pushReal(0.0f); // den
        context.pushReal(1.0f); // num
        Atan atanOperator = new Atan();

        // Act
        atanOperator.execute(context);

        // Assert
        float result = context.popReal();
        assertEquals(90.0f, result, 0.001f, "The atan2 of (1, 0) should be 90 degrees.");
    }
}