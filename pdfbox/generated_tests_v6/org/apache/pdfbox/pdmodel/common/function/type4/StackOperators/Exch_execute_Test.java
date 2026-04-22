package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.EmptyStackException;
import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Exch_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        context.setStack(stack); // Assuming a setter method exists to set the stack
        Exch instance = new Exch();
        instance.execute(context);
        Assertions.assertEquals("first", stack.pop());
        Assertions.assertEquals("second", stack.pop());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push("onlyOne");
        context.setStack(stack); // Assuming a setter method exists to set the stack
        Exch instance = new Exch();
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    public void nullContextTest() throws Exception {
        Exch instance = new Exch();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }
}