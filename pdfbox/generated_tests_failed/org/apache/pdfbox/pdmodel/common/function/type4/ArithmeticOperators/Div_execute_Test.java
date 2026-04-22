package org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic;

import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic.Div; // Added import for Div class
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.util.EmptyStackException;

public class Div_execute_Test {

    @Test
    void execute_EmptyStack_ThrowsEmptyStackExceptionForNum2() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void execute_NonNumberForNum2_ThrowsClassCastException() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(5)); // This will be num1 (popped second)
        stack.push("not a number"); // This will be num2 (popped first)
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }

    @Test
    void execute_SingleNumberStack_ThrowsEmptyStackExceptionForNum1() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(2)); // This will be num2 (popped first)
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void execute_NonNumberForNum1_ThrowsClassCastException() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push("not a number"); // This will be num1 (popped second)
        stack.push(Integer.valueOf(2)); // This will be num2 (popped first)
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }

    @Test
    void execute_DivideByZero_PositiveNumerator_ReturnsPositiveInfinity() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(5.0f)); // This is val_for_num1
        stack.push(Float.valueOf(0.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(Float.POSITIVE_INFINITY, (Float) result, 0.0001f);
    }

    @Test
    void execute_DivideByZero_NegativeNumerator_ReturnsNegativeInfinity() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(-5.0f)); // This is val_for_num1
        stack.push(Float.valueOf(0.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(Float.NEGATIVE_INFINITY, (Float) result, 0.0001f);
    }

    @Test
    void execute_DivideByZero_ZeroNumerator_ReturnsNaN() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(0.0f)); // This is val_for_num1
        stack.push(Float.valueOf(0.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertTrue(Float.isNaN((Float) result));
    }

    @Test
    void execute_NormalDivision_PositiveNumbers_ReturnsCorrectResult() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(10.0f)); // This is val_for_num1
        stack.push(Float.valueOf(2.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(5.0f, (Float) result, 0.0001f);
    }

    @Test
    void execute_NormalDivision_NegativeNumbers_ReturnsCorrectResult() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(-10.0f)); // This is val_for_num1
        stack.push(Float.valueOf(-2.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(5.0f, (Float) result, 0.0001f);
    }

    @Test
    void execute_NormalDivision_MixedSigns_ReturnsCorrectResult() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(10.0f)); // This is val_for_num1
        stack.push(Float.valueOf(-2.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(-5.0f, (Float) result, 0.0001f);
    }

    @Test
    void execute_NormalDivision_FractionalResult_ReturnsCorrectResult() throws Exception {
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(Float.valueOf(10.0f)); // This is val_for_num1
        stack.push(Float.valueOf(4.0f)); // This is val_for_num2
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object result = resultStack.pop();
        Assertions.assertEquals(2.5f, (Float) result, 0.0001f);
    }
}