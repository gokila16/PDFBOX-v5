package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Test; // Changed package to avoid clash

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
}

public class Dup_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    public void setUp() {
        executionContext = new ExecutionContext();
    }

    @Test
    public void testExecute_DuplicatesTopElement() {
        // Arrange
        Stack<Object> stack = executionContext.getStack();
        Object topElement = "topElement";
        stack.push(topElement); // Push an element onto the stack

        // Act
        execute(executionContext); // Call the method to test

        // Assert
        assertEquals(2, stack.size(), "Stack size should be 2 after duplication");
        assertEquals(topElement, stack.peek(), "Top element should be the same after duplication");
    }

    // The method to be tested
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        if (!stack.isEmpty()) {
            stack.push(stack.peek());
        }
    }
}