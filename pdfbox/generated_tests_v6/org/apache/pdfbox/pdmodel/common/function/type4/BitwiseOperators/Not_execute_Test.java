package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Not_execute_Test {

    @Test
    void testExecuteWithBooleanInput() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push(true);
        Not.execute(context);
        Assertions.assertEquals(false, stack.pop());
    }

    @Test
    void testExecuteWithIntegerInput() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push(5);
        Not.execute(context);
        Assertions.assertEquals(-5, stack.pop());
    }

    @Test
    void testExecuteWithInvalidInput() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push("invalid");
        Assertions.assertThrows(ClassCastException.class, () -> Not.execute(context));
    }
}