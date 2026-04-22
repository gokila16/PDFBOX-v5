package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Ceiling; // Corrected import path for Ceiling
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Ceiling_execute_Test {

    @Test
    void execute_pushesIntegerWhenInputIsInteger() throws Exception {
        // Setup:
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Integer inputNumber = 10;
        // Corrected: Interact directly with the ExecutionContext's internal stack, avoiding chained calls
        Stack<Object> contextStack = context.getStack();
        contextStack.push(inputNumber);

        // Method calls:
        instance.execute(context);
        // Corrected: Get the stack as Stack<Object> based on compilation error
        Stack<Object> resultStack = context.getStack();
        Object actual = resultStack.peek();

        // Assertions:
        Assertions.assertEquals(inputNumber, actual);
        Assertions.assertTrue(actual instanceof Integer); // Added assertion for type verification
        Assertions.assertEquals(1, resultStack.size());
    }

    @Test
    void execute_pushesCeiledFloatWhenInputIsFloat() throws Exception {
        // Setup:
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Float inputNumber = 10.5f;
        // Corrected: Interact directly with the ExecutionContext's internal stack, avoiding chained calls
        Stack<Object> contextStack = context.getStack();
        contextStack.push(inputNumber);

        // Method calls:
        instance.execute(context);
        // Corrected: Get the stack as Stack<Object> based on compilation error
        Stack<Object> resultStack = context.getStack();
        Object actual = resultStack.peek();

        // Assertions:
        // Corrected: Cast to Float and use delta for float comparison
        Assertions.assertEquals(11.0f, (Float) actual, 0.0001f);
        Assertions.assertTrue(actual instanceof Float);
        Assertions.assertEquals(1, resultStack.size());
    }

    @Test
    void execute_pushesCeiledFloatWhenInputIsDouble() throws Exception {
        // Setup:
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Double inputNumber = 10.1d;
        // Corrected: Interact directly with the ExecutionContext's internal stack, avoiding chained calls
        Stack<Object> contextStack = context.getStack();
        contextStack.push(inputNumber);

        // Method calls:
        instance.execute(context);
        // Corrected: Get the stack as Stack<Object> based on compilation error
        Stack<Object> resultStack = context.getStack();
        Object actual = resultStack.peek();

        // Assertions:
        // Corrected: Cast to Float and use delta for float comparison
        Assertions.assertEquals(11.0f, (Float) actual, 0.0001f);
        Assertions.assertTrue(actual instanceof Float);
        Assertions.assertEquals(1, resultStack.size());
    }
}