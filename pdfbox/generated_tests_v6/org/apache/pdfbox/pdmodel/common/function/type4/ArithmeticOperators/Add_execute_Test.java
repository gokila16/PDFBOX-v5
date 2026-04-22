package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Add_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(5);
        context.getStack().push(10);
        Add.execute(context);
        Assertions.assertEquals(15, context.getStack().pop());
    }

    @Test
    void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Integer.MAX_VALUE);
        context.getStack().push(1);
        Add.execute(context);
        Assertions.assertEquals(2147483648.0f, context.getStack().pop());
    }

    @Test
    void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> Add.execute((ExecutionContext) null));
    }
}