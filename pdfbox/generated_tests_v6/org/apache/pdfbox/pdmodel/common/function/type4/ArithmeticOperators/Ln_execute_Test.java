package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Ln_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(10.0); // Assuming a method to push a number onto the context
        instance.execute(context);
        Assertions.assertEquals(Float.valueOf(Math.log(10.0)), context.getStack().pop());
    }

    @Test
    void edgeCaseTest() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(1.0); // Assuming a method to push a number onto the context
        instance.execute(context);
        Assertions.assertEquals(Float.valueOf(Math.log(1.0)), context.getStack().pop());
    }

    @Test
    void nullInputTest() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber((Double) null); // Assuming a method to push a number onto the context
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}