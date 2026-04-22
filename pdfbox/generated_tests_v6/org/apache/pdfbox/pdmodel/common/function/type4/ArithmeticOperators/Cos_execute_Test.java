package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Cos_execute_Test {

    @Test
    void testExecuteWithValidAngle() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(45.0f); // Push a valid angle (45 degrees) onto the stack
        instance.execute(context);
        Assertions.assertEquals(0.7071f, context.getStack().pop(), 0.0001f); // Check if the result is approximately 0.7071
    }

    @Test
    void testExecuteWithZeroAngle() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(0.0f); // Push zero angle onto the stack
        instance.execute(context);
        Assertions.assertEquals(1.0f, context.getStack().pop()); // Check if the result is 1.0
    }

    @Test
    void testExecuteWithEmptyStack() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context)); // Expecting NullPointerException due to empty stack
    }
}