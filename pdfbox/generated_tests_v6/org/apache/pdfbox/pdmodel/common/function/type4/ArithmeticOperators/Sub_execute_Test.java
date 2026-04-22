package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Sub_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5);
        context.pushNumber(3);
        Sub.execute(context);
        assertEquals(2, context.getStack().pop());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(Integer.MAX_VALUE);
        context.pushNumber(-1);
        Sub.execute(context);
        assertEquals((float) (Integer.MAX_VALUE + 1L), context.getStack().pop());
    }

    @Test
    public void invalidInputTest() throws Exception {
        assertThrows(NullPointerException.class, () -> Sub.execute((ExecutionContext) null));
    }
}