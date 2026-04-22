package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import java.util.EmptyStackException;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; // Added missing import for ExecutionContext

public class Div_execute_Test {

    @Test
    public void dividesPositiveNumbers() throws Exception {
        // Scenario: Divides two positive numbers, resulting in a finite positive float.
        // Covers branches: Branch 1 (returns Number), Branch 2 (returns Number), Branch 3 (false)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack();
        stack.push(Float.valueOf(2.0f)); // num1
        stack.push(Float.valueOf(4.0f)); // num2
        // Method calls:
        instance.execute(context);
        // Assertions:
        Number result = stack.pop();
        Assertions.assertEquals(0.5f, result.floatValue(), 0.0001f);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void dividesPositiveByZero() throws Exception {
        // Scenario: Divides a positive number by zero, resulting in positive infinity.
        // Covers branches: Branch 1 (returns Number), Branch 2 (returns Number), Branch 3 (true)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack();
        stack.push(Float.valueOf(5.0f)); // num1
        stack.push(Float.valueOf(0.0f)); // num2
        // Method calls:
        instance.execute(context);
        // Assertions:
        Number result = stack.pop();
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result.floatValue());
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void dividesNegativeByZero() throws Exception {
        // Scenario: Divides a negative number by zero, resulting in negative infinity.
        // Covers branches: Branch 1 (returns Number), Branch 2 (returns Number), Branch 3 (true)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack();
        stack.push(Float.valueOf(-5.0f)); // num1
        stack.push(Float.valueOf(0.0f)); // num2
        // Method calls:
        instance.execute(context);
        // Assertions:
        Number result = stack.pop();
        Assertions.assertEquals(Float.NEGATIVE_INFINITY, result.floatValue());
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void dividesZeroByZero() throws Exception {
        // Scenario: Divides zero by zero, resulting in NaN (Not a Number).
        // Covers branches: Branch 1 (returns Number), Branch 2 (returns Number), Branch 3 (true)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack();
        stack.push(Float.valueOf(0.0f)); // num1
        stack.push(Float.valueOf(0.0f)); // num2
        // Method calls:
        instance.execute(context);
        // Assertions:
        Number result = stack.pop();
        Assertions.assertTrue(Float.isNaN(result.floatValue()));
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void throwsExceptionWhenStackIsEmpty() {
        // Scenario: `execute` throws `EmptyStackException` when the stack is empty before the first `popNumber()` call.
        // Covers branches: Branch 1 (throws EmptyStackException)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack(); // Stack is empty
        // Method calls:
        Assertions.assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void throwsExceptionWhenStackHasOneNumber() {
        // Scenario: `execute` throws `EmptyStackException` when the stack has only one number before the second `popNumber()` call.
        // Covers branches: Branch 1 (returns Number), Branch 2 (throws EmptyStackException)
        // Setup:
        Div instance = new Div();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        java.util.Stack<Number> stack = context.getStack();
        stack.push(Float.valueOf(10.0f)); // num1
        // Method calls:
        Assertions.assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        Assertions.assertEquals(1, stack.size());
    }
}