package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Floor_execute_Test {

    @Test
    void happyPathWithIntegerInput() throws Exception {
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5); // Assuming a method to push number for testing
        instance.execute(context);
        Assertions.assertEquals(5, context.getStack().peek());
    }

    @Test
    void happyPathWithFloatInput() throws Exception {
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5.7f); // Assuming a method to push number for testing
        instance.execute(context);
        Assertions.assertEquals(5.0f, context.getStack().peek());
    }

    @Test
    void nullInputThrowsException() throws Exception {
        Floor instance = new Floor();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }
}