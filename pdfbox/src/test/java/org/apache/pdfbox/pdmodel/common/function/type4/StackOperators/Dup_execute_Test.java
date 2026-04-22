package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test; // Required for JUnit 5 test methods

public class Dup_execute_Test {

    // Assuming Dup and ExecutionContext classes are available in the environment.
    // For compilation purposes, we might need dummy classes if they are not
    // part of the standard library or provided in the context.
    // Since the prompt asks for "raw Java source code" and implies these exist,
    // I will not define them here.

    @Test
    public void executeThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup:
        Dup instance = new Dup();
        ExecutionContext context = null;

        // Assertions:
        org.junit.jupiter.api.Assertions.assertThrows(java.lang.NullPointerException.class, () -> instance.execute(context));
    }

    @Test
    public void executeThrowsEmptyStackExceptionWhenStackIsEmpty() throws Exception {
        // Setup:
        Dup instance = new Dup();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<java.lang.Object> stack = context.getStack();
        org.junit.jupiter.api.Assertions.assertTrue(stack.isEmpty());

        // Assertions:
        org.junit.jupiter.api.Assertions.assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    public void executeSuccessfullyDuplicatesTopElementWhenStackIsNotEmpty() throws Exception {
        // Setup:
        Dup instance = new Dup();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<java.lang.Object> stack = context.getStack();
        java.lang.Object initialElement = new java.lang.Object();
        stack.push(initialElement);
        int initialSize = stack.size();
        java.lang.Object topElementBefore = stack.peek();

        // Method calls:
        instance.execute(context);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertEquals(initialSize + 1, stack.size());
        org.junit.jupiter.api.Assertions.assertSame(topElementBefore, stack.peek());
        stack.pop(); // Remove the duplicated element
        org.junit.jupiter.api.Assertions.assertSame(topElementBefore, stack.peek()); // Verify the original top element is still there
    }
}