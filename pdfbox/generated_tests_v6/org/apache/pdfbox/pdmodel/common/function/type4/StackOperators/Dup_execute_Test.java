package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.Stack;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Dup_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push("topElement");
        context.setStack(stack); // TODO: Implement this method in ExecutionContext
        Dup.execute(context);
        Assertions.assertEquals("topElement", stack.peek());
    }

    @Test
    public void emptyStackTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        context.setStack(stack); // TODO: Implement this method in ExecutionContext
        Assertions.assertThrows(EmptyStackException.class, () -> stack.peek());
    }

    @Test
    public void nullContextTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> Dup.execute((ExecutionContext) null));
    }
}