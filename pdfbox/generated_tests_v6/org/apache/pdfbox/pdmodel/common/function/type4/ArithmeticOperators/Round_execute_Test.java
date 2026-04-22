package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Round_execute_Test {

    @Test
    void testExecuteWithInteger() throws Exception {
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(5); // Assuming pushNumber is a method to add a number to the context
        instance.execute(context);
        Assertions.assertEquals(5, context.getStack().peek());
    }

    @Test
    void testExecuteWithFloat() throws Exception {
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(5.7f); // Assuming pushNumber is a method to add a number to the context
        instance.execute(context);
        Assertions.assertEquals(6.0f, context.getStack().peek());
    }

    @Test
    void testExecuteWithNull() throws Exception {
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}