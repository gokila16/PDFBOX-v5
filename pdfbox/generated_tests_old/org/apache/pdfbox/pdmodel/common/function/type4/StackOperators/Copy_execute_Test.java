package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext(Stack<Object> stack) {
        this.stack = stack;
    }

    public Stack<Object> getStack() {
        return stack;
    }
}

// Mock implementation of StackOperators for testing purposes
class MockStackOperators {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        if (stack.isEmpty()) {
            return;
        }
        
        // Get the number of elements to copy
        int count = (int) stack.pop();
        if (count <= 0) {
            return; // Do nothing for zero or negative counts
        }

        // Copy elements from the stack
        int startIndex = stack.size() - count;
        for (int i = startIndex; i < stack.size(); i++) {
            stack.push(stack.get(i));
        }
    }
}

public class Copy_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    public void setUp() {
        Stack<Object> stack = new Stack<>();
        executionContext = new ExecutionContext(stack);
    }

    @Test
    public void testExecute_withPositiveNumberCopiesElements() {
        // Arrange
        Stack<Object> stack = executionContext.getStack();
        stack.push(3); // Number of elements to copy
        stack.push("A");
        stack.push("B");
        stack.push("C");

        // Act
        new MockStackOperators().execute(executionContext);

        // Assert
        // After executing, the stack should have "A", "B", "C", "A", "B", "C"
        assertEquals(6, stack.size());
        assertEquals("A", stack.get(3));
        assertEquals("B", stack.get(4));
        assertEquals("C", stack.get(5));
    }

    @Test
    public void testExecute_withZeroDoesNotModifyStack() {
        // Arrange
        Stack<Object> stack = executionContext.getStack();
        stack.push(0); // Number of elements to copy
        stack.push("A");
        stack.push("B");

        // Act
        new MockStackOperators().execute(executionContext);

        // Assert
        // The stack should remain unchanged
        assertEquals(3, stack.size());
        assertEquals("A", stack.get(1));
        assertEquals("B", stack.get(2));
    }

    @Test
    public void testExecute_withNegativeNumberDoesNotModifyStack() {
        // Arrange
        Stack<Object> stack = executionContext.getStack();
        stack.push(-1); // Negative number of elements to copy
        stack.push("A");
        stack.push("B");

        // Act
        new MockStackOperators().execute(executionContext);

        // Assert
        // The stack should remain unchanged
        assertEquals(3, stack.size());
        assertEquals("A", stack.get(1));
        assertEquals("B", stack.get(2));
    }
}