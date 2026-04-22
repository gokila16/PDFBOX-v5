package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import java.util.EmptyStackException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Div_execute_Test {

    @Test
    public void happyPathDivision() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(10);
        context.pushNumber(2);
        instance.execute(context);
        assertEquals(5.0f, context.getStack().peek());
    }

    @Test
    public void divisionByZero() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(10);
        context.pushNumber(0);
        assertThrows(ArithmeticException.class, () -> instance.execute(context));
    }

    @Test
    public void insufficientNumbers() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(10);
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}