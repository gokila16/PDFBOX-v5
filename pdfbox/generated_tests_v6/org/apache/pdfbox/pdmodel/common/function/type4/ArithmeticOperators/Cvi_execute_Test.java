package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Cvi;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Cvi_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5); // Assuming a method to push a number onto the context
        Cvi instance = new Cvi();
        instance.execute(context);
        Assertions.assertEquals(5, context.getStack().peek());
    }

    @Test
    void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Cvi instance = new Cvi();
        instance.execute(context);
        Assertions.assertTrue(context.getStack().isEmpty());
    }

    @Test
    void nullContextTest() throws Exception {
        Cvi instance = new Cvi();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }
}