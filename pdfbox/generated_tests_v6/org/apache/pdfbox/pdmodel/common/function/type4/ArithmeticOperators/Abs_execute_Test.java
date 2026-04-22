package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Abs;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Operators;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Abs_execute_Test {

    @Test
    void testExecuteWithInteger() throws Exception {
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(5); // Assuming pushNumber is a method to add a number to the context
        instance.execute(context);
        Assertions.assertEquals(5, context.getStack().peek());
    }

    @Test
    void testExecuteWithNegativeInteger() throws Exception {
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(-10); // Assuming pushNumber is a method to add a number to the context
        instance.execute(context);
        Assertions.assertEquals(10, context.getStack().peek());
    }

    @Test
    void testExecuteWithFloat() throws Exception {
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(-3.14f); // Assuming pushNumber is a method to add a number to the context
        instance.execute(context);
        Assertions.assertEquals(3.14f, context.getStack().peek());
    }
}