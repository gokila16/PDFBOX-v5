package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Index_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        context.setStack(stack);
        Index.execute(context);
        Assertions.assertEquals("second", stack.peek());
    }

    @Test
    void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        context.setStack(stack);
        Index.execute(context);
        Assertions.assertEquals("third", stack.peek());
    }

    @Test
    void exceptionTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        stack.push((Number) -1); // casting to Number
        context.setStack(stack);
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> Index.execute(context));
        Assertions.assertEquals("rangecheck: -1", exception.getMessage());
    }
}