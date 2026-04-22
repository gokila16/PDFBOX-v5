package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
// Removed: import org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic.Neg;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Neg_execute_Test {

    @Test
    public void negatesIntegerMinValue() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(Integer.MIN_VALUE);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Float.valueOf(-((float)Integer.MIN_VALUE)), result);
    }

    @Test
    public void negatesPositiveInteger() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(5);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Integer.valueOf(-5), result);
    }

    @Test
    public void negatesNegativeInteger() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(-10);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Integer.valueOf(10), result);
    }

    @Test
    public void negatesZeroInteger() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(0);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Integer.valueOf(0), result);
    }

    @Test
    public void negatesFloat() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(5.5f);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Float.valueOf(-5.5f), result);
    }

    @Test
    public void negatesDouble() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(10.25d);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Float.valueOf(-10.25f), result);
    }

    @Test
    public void negatesLong() throws Exception {
        // Setup
        Neg instance = new Neg();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack(); // Fix: Changed Stack<Number> to Stack<Object>
        stack.push(123L);

        // Method calls
        instance.execute(context);

        // Assertions
        Object resultObj = stack.pop(); // Fix: Pop as Object
        Number result = (Number) resultObj; // Fix: Cast to Number
        Assertions.assertEquals(Float.valueOf(-123.0f), result);
    }
}