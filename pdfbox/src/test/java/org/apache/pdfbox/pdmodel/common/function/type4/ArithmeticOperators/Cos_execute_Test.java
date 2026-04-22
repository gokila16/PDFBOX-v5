package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import java.util.EmptyStackException;
// The import for ExecutionContext is removed as it is not listed in SOURCE FILE IMPORTS
// and is not a JUnit 5 or Java SE class, as per constraint 5.
// It is assumed that ExecutionContext is in the same package as Cos_execute_Test,
// or otherwise accessible without an explicit import.

public class Cos_execute_Test {

    @Test
    public void execute_zeroDegrees_pushesOne() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Float> stack = context.getStack();
        stack.push(0.0f);

        instance.execute(context);

        Assertions.assertEquals(1.0f, stack.pop(), 0.0001f);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void execute_ninetyDegrees_pushesZero() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Float> stack = context.getStack();
        stack.push(90.0f);

        instance.execute(context);

        Assertions.assertEquals(0.0f, stack.pop(), 0.0001f);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void execute_oneEightyDegrees_pushesMinusOne() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Float> stack = context.getStack();
        stack.push(180.0f);

        instance.execute(context);

        Assertions.assertEquals(-1.0f, stack.pop(), 0.0001f);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void execute_sixtyDegrees_pushesHalf() throws Exception {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Float> stack = context.getStack();
        stack.push(60.0f);

        instance.execute(context);

        Assertions.assertEquals(0.5f, stack.pop(), 0.0001f);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void execute_emptyStack_throwsEmptyStackException() {
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        // No value is pushed onto context's stack, so popReal() will fail.

        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}