package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Exp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Exp_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(2); // exponent
        context.pushNumber(3); // base
        Exp instance = new Exp();
        instance.execute(context);
        Assertions.assertEquals(8.0f, context.getStack().pop());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(0); // exponent
        context.pushNumber(5); // base
        Exp instance = new Exp();
        instance.execute(context);
        Assertions.assertEquals(1.0f, context.getStack().pop());
    }

    @Test
    public void nullContextTest() throws Exception {
        Exp instance = new Exp();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }
}