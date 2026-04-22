package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.Stack;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Pop_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push(new Object()); // Add an object to the stack
        context.setStack(stack); // Assuming a method to set the stack in ExecutionContext
        Pop.execute(context);
        assertEquals(0, stack.size(), "Stack should be empty after pop");
    }

    @Test
    public void emptyStackTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>(); // Create an empty stack
        context.setStack(stack); // Assuming a method to set the stack in ExecutionContext
        assertThrows(EmptyStackException.class, () -> Pop.execute(context), "Should throw EmptyStackException when popping from an empty stack");
    }

    @Test
    public void nullContextTest() throws Exception {
        assertThrows(NullPointerException.class, () -> Pop.execute((ExecutionContext) null), "Should throw NullPointerException when context is null");
    }
}