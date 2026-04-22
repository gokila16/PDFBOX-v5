package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Roll_execute_Test {

    @Test
    public void happyPathPositiveRoll() throws Exception {
        Roll instance = new Roll();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        context.setStack(stack);
        instance.execute(context);
        Assertions.assertEquals(List.of(4, 5, 1, 2, 3), stack);
    }

    @Test
    public void edgeCaseZeroRoll() throws Exception {
        Roll instance = new Roll();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        context.setStack(stack);
        instance.execute(context);
        Assertions.assertEquals(List.of(1, 2, 3), stack);
    }

    @Test
    public void expectedExceptionNegativeRange() throws Exception {
        Roll instance = new Roll();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = new Stack<>();
        stack.push(1);
        stack.push(-1); // This will cause the exception
        context.setStack(stack);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }
}