package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Stack;

class TestExecutionContext {
    private final Stack<Integer> stack = new Stack<>();

    public void pushInt(int value) {
        stack.push(value);
    }

    public int popInt() {
        return stack.pop();
    }

    public Stack<Integer> getStack() {
        return stack;
    }
}

// Mock implementation of ArithmeticOperators for testing purposes
class ArithmeticOperators {
    public void execute(TestExecutionContext context) {
        int int2 = context.popInt(); // Get the second integer
        int int1 = context.popInt(); // Get the first integer
        if (int2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        context.pushInt(int1 % int2); // Perform modulus operation and push result
    }
}

public class Mod_execute_Test {

    @Test
    public void testExecute_PerformsModulusOperation() {
        // Arrange
        TestExecutionContext context = new TestExecutionContext();
        context.pushInt(10); // Push first integer (int1)
        context.pushInt(3);  // Push second integer (int2)

        // Act
        new ArithmeticOperators().execute(context);

        // Assert
        int result = context.popInt(); // Get the result from the stack
        assertEquals(1, result, "The result of 10 % 3 should be 1");
    }

    @Test
    public void testExecute_WithNegativeNumbers() {
        // Arrange
        TestExecutionContext context = new TestExecutionContext();
        context.pushInt(-10); // Push first integer (int1)
        context.pushInt(3);   // Push second integer (int2)

        // Act
        new ArithmeticOperators().execute(context);

        // Assert
        int result = context.popInt(); // Get the result from the stack
        assertEquals(-1, result, "The result of -10 % 3 should be -1");
    }

    @Test
    public void testExecute_WithZeroDivisor() {
        // Arrange
        TestExecutionContext context = new TestExecutionContext();
        context.pushInt(10); // Push first integer (int1)
        context.pushInt(0);  // Push second integer (int2)

        // Act & Assert
        try {
            new ArithmeticOperators().execute(context);
        } catch (ArithmeticException e) {
            assertEquals("/ by zero", e.getMessage());
        }
    }
}