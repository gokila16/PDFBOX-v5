package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

public class Floor_execute_Test {

    @Test
    void execute_emptyStack_throwsEmptyStackException() {
        ArithmeticOperators.Floor instance = new ArithmeticOperators.Floor();
        ExecutionContext context = new ExecutionContext(null);
        assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void execute_withInteger_pushesOriginalInteger() throws Exception {
        ArithmeticOperators.Floor instance = new ArithmeticOperators.Floor();
        ExecutionContext context = new ExecutionContext(null);
        Integer inputNumber = 5;
        Stack<Object> stack = context.getStack();
        stack.push(inputNumber);
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object poppedResult = resultStack.pop();
        assertEquals(inputNumber, poppedResult);
        assertTrue(resultStack.isEmpty());
    }

    @Test
    void execute_withFloat_pushesFlooredFloat() throws Exception {
        ArithmeticOperators.Floor instance = new ArithmeticOperators.Floor();
        ExecutionContext context = new ExecutionContext(null);
        Float inputNumber = 5.7f;
        Stack<Object> stack = context.getStack();
        stack.push(inputNumber);
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object poppedResult = resultStack.pop();
        assertEquals(5.0f, poppedResult);
        assertTrue(resultStack.isEmpty());
    }

    @Test
    void execute_withDouble_pushesFlooredFloat() throws Exception {
        ArithmeticOperators.Floor instance = new ArithmeticOperators.Floor();
        ExecutionContext context = new ExecutionContext(null);
        Double inputNumber = 10.3d;
        Stack<Object> stack = context.getStack();
        stack.push(inputNumber);
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object poppedResult = resultStack.pop();
        assertEquals(10.0f, poppedResult);
        assertTrue(resultStack.isEmpty());
    }

    @Test
    void execute_withLong_pushesFlooredFloat() throws Exception {
        ArithmeticOperators.Floor instance = new ArithmeticOperators.Floor();
        ExecutionContext context = new ExecutionContext(null);
        Long inputNumber = 123L;
        Stack<Object> stack = context.getStack();
        stack.push(inputNumber);
        instance.execute(context);
        Stack<Object> resultStack = context.getStack();
        Object poppedResult = resultStack.pop();
        assertEquals(123.0f, poppedResult);
        assertTrue(resultStack.isEmpty());
    }
}