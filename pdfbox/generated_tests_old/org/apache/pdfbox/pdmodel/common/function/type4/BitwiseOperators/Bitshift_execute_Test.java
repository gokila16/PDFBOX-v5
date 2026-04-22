package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext() {
        this.stack = new Stack<>();
    }

    public Stack<Object> getStack() {
        return stack;
    }

    public void pushToStack(Object value) {
        stack.push(value);
    }
}

class BitwiseOperatorExecutor {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        int shift = (Integer) stack.pop();
        int int1 = (Integer) stack.pop();
        if (shift < 0) {
            int result = int1 >> Math.abs(shift);
            stack.push(result);
        } else {
            int result = int1 << shift;
            stack.push(result);
        }
    }
}

public class BitshiftExecuteTest { // Renamed to avoid conflict

    private BitwiseOperatorExecutor bitwiseOperatorExecutor;
    private ExecutionContext executionContext;

    @BeforeEach
    public void setUp() {
        bitwiseOperatorExecutor = new BitwiseOperatorExecutor();
        executionContext = new ExecutionContext();
    }

    @Test
    public void testLeftShift() {
        // Arrange
        executionContext.pushToStack(2); // shift amount
        executionContext.pushToStack(3); // value to shift

        // Act
        bitwiseOperatorExecutor.execute(executionContext);

        // Assert
        int expectedResult = 3 << 2; // 3 shifted left by 2 is 12
        int actualResult = (Integer) executionContext.getStack().pop();
        assertEquals(expectedResult, actualResult, "The left shift result should be correct.");
    }

    @Test
    public void testRightShift() {
        // Arrange
        executionContext.pushToStack(-2); // shift amount (negative for right shift)
        executionContext.pushToStack(12); // value to shift

        // Act
        bitwiseOperatorExecutor.execute(executionContext);

        // Assert
        int expectedResult = 12 >> 2; // 12 shifted right by 2 is 3
        int actualResult = (Integer) executionContext.getStack().pop();
        assertEquals(expectedResult, actualResult, "The right shift result should be correct.");
    }
}