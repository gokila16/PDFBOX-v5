package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;

public class Bitshift_execute_Test {

    @Test
    public void shouldPerformRightShiftWhenShiftIsNegative() throws Exception {
        // Setup:
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Assuming getStack() returns a mutable stack
        stack.push(Integer.valueOf(10)); // int1
        stack.push(Integer.valueOf(-1)); // shift

        // Method calls:
        instance.execute(context);

        // Assertions:
        Object result = stack.pop();
        Assertions.assertEquals(Integer.valueOf(5), result);
    }

    @Test
    public void shouldPerformLeftShiftWhenShiftIsPositive() throws Exception {
        // Setup:
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Assuming getStack() returns a mutable stack
        stack.push(Integer.valueOf(5)); // int1
        stack.push(Integer.valueOf(2)); // shift

        // Method calls:
        instance.execute(context);

        // Assertions:
        Object result = stack.pop();
        Assertions.assertEquals(Integer.valueOf(20), result);
    }

    @Test
    public void shouldPerformLeftShiftWhenShiftIsZero() throws Exception {
        // Setup:
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Assuming getStack() returns a mutable stack
        stack.push(Integer.valueOf(7)); // int1
        stack.push(Integer.valueOf(0)); // shift

        // Method calls:
        instance.execute(context);

        // Assertions:
        Object result = stack.pop();
        Assertions.assertEquals(Integer.valueOf(7), result);
    }
}