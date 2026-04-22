package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Atan_execute_Test {

    @Test
    void testExecuteHappyPath() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushReal(1.0f);
        context.pushReal(1.0f);
        instance.execute(context);
        Assertions.assertEquals(45.0f, context.getStack().popReal());
    }

    @Test
    void testExecuteNegativeAngle() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushReal(1.0f);
        context.pushReal(-1.0f);
        instance.execute(context);
        Assertions.assertEquals(315.0f, context.getStack().popReal());
    }

    @Test
    void testExecuteZeroDenominator() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushReal(0.0f);
        context.pushReal(1.0f);
        instance.execute(context);
        Assertions.assertEquals(90.0f, context.getStack().popReal());
    }
}