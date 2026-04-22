package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Neg;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Operators;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Neg_execute_Test {

    @Test
    void testExecuteWithIntegerMinValue() throws Exception {
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(Integer.MIN_VALUE);
        instance.execute(context);
        Assertions.assertEquals(-Integer.MIN_VALUE, context.getStack().peek());
    }

    @Test
    void testExecuteWithPositiveInteger() throws Exception {
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(5);
        instance.execute(context);
        Assertions.assertEquals(-5, context.getStack().peek());
    }

    @Test
    void testExecuteWithFloat() throws Exception {
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(3.14f);
        instance.execute(context);
        Assertions.assertEquals(-3.14f, context.getStack().peek());
    }
}