package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import java.util.EmptyStackException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IDiv_execute_Test {

    @Test
    public void happyPathDivision() throws Exception {
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(10);
        context.getStack().push(2);
        instance.execute(context);
        assertEquals(5, context.getStack().pop());
    }

    @Test
    public void divisionByZero() throws Exception {
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(10);
        context.getStack().push(0);
        assertThrows(ArithmeticException.class, () -> instance.execute(context));
    }

    @Test
    public void insufficientOperands() throws Exception {
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(10);
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}