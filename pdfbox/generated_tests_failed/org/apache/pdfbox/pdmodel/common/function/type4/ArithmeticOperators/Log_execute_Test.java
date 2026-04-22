package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import java.lang.Number;
import java.lang.Float;
import java.lang.Double;
import java.lang.Integer;
import java.util.EmptyStackException;

// The previous import for Log was incorrect as the package 'org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic' does not exist.
// Given the test class's package, it is assumed that the Log class resides in the same package,
// thus no explicit import is needed for Log.
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Log_execute_Test {

    @Test
    void execute_positiveNumber_pushesCorrectLog10Float() throws Exception {
        // Setup:
        Log instance = new Log();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected type based on compilation error
        stack.push(Double.valueOf(100.0));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Number result = (Number) stack.peek(); // Cast needed as stack is now Stack<Object>
        assertEquals(Float.valueOf(2.0f), result);
    }

    @Test
    void execute_zero_pushesNegativeInfinityFloat() throws Exception {
        // Setup:
        Log instance = new Log();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected type based on compilation error
        stack.push(Integer.valueOf(0));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Number result = (Number) stack.peek(); // Cast needed as stack is now Stack<Object>
        assertEquals(Float.NEGATIVE_INFINITY, result.floatValue());
    }

    @Test
    void execute_negativeNumber_pushesNaNFloat() throws Exception {
        // Setup:
        Log instance = new Log();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected type based on compilation error
        stack.push(Double.valueOf(-5.0));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Number result = (Number) stack.peek(); // Cast needed as stack is now Stack<Object>
        assertTrue(Float.isNaN(result.floatValue()));
    }

    @Test
    void execute_emptyStack_throwsEmptyStackException() {
        // Setup:
        Log instance = new Log();
        ExecutionContext context = new ExecutionContext(null);
        // Stack is empty by default

        // Assertions:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}