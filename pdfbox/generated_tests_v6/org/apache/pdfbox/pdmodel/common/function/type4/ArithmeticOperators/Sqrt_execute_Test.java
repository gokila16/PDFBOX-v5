package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Sqrt; // Added import for Sqrt
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; // Added import for ExecutionContext

class Sqrt_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(4.0f); // Push a non-negative number onto the stack
        instance.execute(context);
        Assertions.assertEquals(2.0f, context.popReal()); // Check that the result is the square root of 4
    }

    @Test
    void negativeInputTest() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(-4.0f); // Push a negative number onto the stack
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }

    @Test
    void zeroInputTest() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(0.0f); // Push zero onto the stack
        instance.execute(context);
        Assertions.assertEquals(0.0f, context.popReal()); // Check that the result is the square root of 0
    }
}