package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Copy_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push(2); // Number to duplicate
        stack.push("element1");
        stack.push("element2");
        context.setStack(stack); // Assuming a method to set the stack
        Copy.execute(context);
        Assertions.assertEquals(4, stack.size());
        Assertions.assertEquals("element1", stack.get(2));
        Assertions.assertEquals("element2", stack.get(3));
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push(0); // Number to duplicate
        stack.push("element1");
        context.setStack(stack); // Assuming a method to set the stack
        Copy.execute(context);
        Assertions.assertEquals(2, stack.size());
        Assertions.assertEquals("element1", stack.peek());
    }

    @Test
    public void exceptionTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        context.setStack(stack); // Assuming a method to set the stack
        Assertions.assertThrows(NullPointerException.class, () -> Copy.execute(context));
    }
}