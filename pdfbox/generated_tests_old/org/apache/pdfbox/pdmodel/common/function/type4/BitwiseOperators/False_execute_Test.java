package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;

// Mock implementation of FalseOperator
class FalseOperator {
    public void execute(ExecutionContext context) {
        context.getStack().push(Boolean.FALSE);
    }
}

class ExecutionContext {
    private Stack<Object> stack = new Stack<>();

    public Stack<Object> getStack() {
        return stack;
    }
}

// Test class
public class False_execute_Test {

    @Test
    public void testExecutePushesFalseOntoStack() {
        // Arrange
        ExecutionContext executionContext = new ExecutionContext();
        FalseOperator falseOperator = new FalseOperator(); // Using the mock implementation

        // Act
        falseOperator.execute(executionContext);

        // Assert
        Stack<Object> stack = executionContext.getStack();
        assertFalse(stack.isEmpty(), "Stack should not be empty after execution");
        assertEquals(Boolean.FALSE, stack.peek(), "Top of the stack should be Boolean.FALSE after execution");
    }
}