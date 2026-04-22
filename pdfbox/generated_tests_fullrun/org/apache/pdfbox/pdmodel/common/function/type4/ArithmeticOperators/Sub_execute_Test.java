package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Stack;
import java.lang.Integer;
import java.lang.Float;
import java.lang.Number;

public class Sub_execute_Test {

    @Test
    public void integerSubtractionWithinRange() throws Exception {
        ArithmeticOperators.Sub instance = new ArithmeticOperators.Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10)); // num1
        stack.push(Integer.valueOf(5));  // num2
        instance.execute(context);
        Object result = stack.pop();
        assertEquals(Integer.class, result.getClass());
        assertEquals(Integer.valueOf(5), (Integer) result);
        assertEquals(true, stack.isEmpty());
    }

    @Test
    public void integerSubtractionOverflow() throws Exception {
        ArithmeticOperators.Sub instance = new ArithmeticOperators.Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(Integer.MAX_VALUE)); // num1
        stack.push(Integer.valueOf(-1));                 // num2
        instance.execute(context);
        Object result = stack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(Float.valueOf((float) (Integer.MAX_VALUE + 1L)), (Float) result);
        assertEquals(true, stack.isEmpty());
    }

    @Test
    public void integerSubtractionUnderflow() throws Exception {
        ArithmeticOperators.Sub instance = new ArithmeticOperators.Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(Integer.MIN_VALUE)); // num1
        stack.push(Integer.valueOf(1));                  // num2
        instance.execute(context);
        Object result = stack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(Float.valueOf((float) (Integer.MIN_VALUE - 1L)), (Float) result);
        assertEquals(true, stack.isEmpty());
    }

    @Test
    public void floatSubtractionBothFloats() throws Exception {
        ArithmeticOperators.Sub instance = new ArithmeticOperators.Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(10.5f)); // num1
        stack.push(Float.valueOf(5.2f));  // num2
        instance.execute(context);
        Object result = stack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(Float.valueOf(10.5f - 5.2f), (Float) result, 0.0001f); // Using delta for float comparison
        assertEquals(true, stack.isEmpty());
    }

    @Test
    public void floatSubtractionMixedTypes() throws Exception {
        ArithmeticOperators.Sub instance = new ArithmeticOperators.Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10)); // num1
        stack.push(Float.valueOf(5.5f));  // num2
        instance.execute(context);
        Object result = stack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(Float.valueOf(10.0f - 5.5f), (Float) result, 0.0001f); // Using delta for float comparison
        assertEquals(true, stack.isEmpty());
    }
}