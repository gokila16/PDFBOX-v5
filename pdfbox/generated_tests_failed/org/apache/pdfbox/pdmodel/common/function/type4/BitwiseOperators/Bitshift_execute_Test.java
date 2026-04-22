package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.EmptyStackException;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Added import for Operators

public class Bitshift_execute_Test {

    @Test
    void shiftNegativePerformsRightShift() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        Integer int1 = 16;
        Integer shift = -2;
        stack.push(int1);
        stack.push(shift);

        // Method calls:
        instance.execute(context);
        Object result = stack.pop();

        // Assertions:
        Assertions.assertEquals(Integer.class, result.getClass());
        Assertions.assertEquals(4, (Integer)result);
        Assertions.assertTrue(stack.empty());
    }

    @Test
    void shiftPositivePerformsLeftShift() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        Integer int1 = 4;
        Integer shift = 2;
        stack.push(int1);
        stack.push(shift);

        // Method calls:
        instance.execute(context);
        Object result = stack.pop();

        // Assertions:
        Assertions.assertEquals(Integer.class, result.getClass());
        Assertions.assertEquals(16, (Integer)result);
        Assertions.assertTrue(stack.empty());
    }

    @Test
    void shiftZeroPerformsLeftShift() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        Integer int1 = 7;
        Integer shift = 0;
        stack.push(int1);
        stack.push(shift);

        // Method calls:
        instance.execute(context);
        Object result = stack.pop();

        // Assertions:
        Assertions.assertEquals(Integer.class, result.getClass());
        Assertions.assertEquals(7, (Integer)result);
        Assertions.assertTrue(stack.empty());
    }

    @Test
    void emptyStackThrowsEmptyStackExceptionForShift() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Stack is empty

        // Assertions:
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void stackWithOneElementThrowsEmptyStackExceptionForInt1() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        Integer shift = 2;
        stack.push(shift);

        // Assertions:
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void nonIntegerShiftThrowsClassCastException() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        Integer int1 = 10;
        String nonIntegerShift = "invalid";
        stack.push(int1);
        stack.push(nonIntegerShift);

        // Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }

    @Test
    void nonIntegerInt1ThrowsClassCastException() throws Exception {
        // Setup:
        Operators.Bitshift instance = new Operators.Bitshift(); // Changed Bitshift to Operators.Bitshift
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        String nonIntegerInt1 = "invalid";
        Integer shift = 2;
        stack.push(nonIntegerInt1);
        stack.push(shift);

        // Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }
}