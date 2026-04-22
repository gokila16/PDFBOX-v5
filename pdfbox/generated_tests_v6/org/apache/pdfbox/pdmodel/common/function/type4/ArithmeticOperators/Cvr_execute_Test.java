package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Cvr_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(5); // Assuming a method to push a number onto the context
        Cvr instance = new Cvr();
        instance.execute(context);
        Assertions.assertEquals(5.0f, context.getStack().peek());
    }

    @Test
    public void emptyStackTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Cvr instance = new Cvr();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }

    @Test
    public void negativeNumberTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(-3); // Assuming a method to push a number onto the context
        Cvr instance = new Cvr();
        instance.execute(context);
        Assertions.assertEquals(-3.0f, context.getStack().peek());
    }
}