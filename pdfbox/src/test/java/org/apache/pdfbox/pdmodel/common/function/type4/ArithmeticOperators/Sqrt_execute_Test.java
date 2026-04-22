package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack; // From SOURCE FILE IMPORTS
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; // Added this import to resolve compilation error

// Assuming ExecutionContext is a public class in the same package
// (org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators)
// or a related package that doesn't require an explicit import based on the problem context.
// It is assumed to have the following public API based on its usage in the method under test
// and the provided construction:
// - public ExecutionContext(Object operators)
// - public float popReal()
// - public Stack<Float> getStack()

public class Sqrt_execute_Test {

    // Helper method to set up ExecutionContext with an input value on its stack
    private ExecutionContext setupContext(float inputValue) {
        // Parameter 1: ExecutionContext context
        // Strategy: constructor_with_args
        // Construction: ExecutionContext context = new ExecutionContext(/* Operators */null);
        ExecutionContext context = new ExecutionContext(null);
        context.getStack().push(inputValue);
        return context;
    }

    @Test
    void testPositiveNumber() throws Exception {
        // Receiver (declaring class instance):
        // Sqrt instance = new Sqrt();
        Sqrt instance = new Sqrt(); 
        ExecutionContext context = setupContext(9.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(3.0f, result, 0.0001f);
    }

    @Test
    void testZero() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(0.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(0.0f, result, 0.0001f);
    }

    @Test
    void testNegativeNumberThrowsException() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(-4.0f);

        assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }

    @Test
    void testPerfectSquare() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(25.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(5.0f, result, 0.0001f);
    }

    @Test
    void testNonPerfectSquare() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(2.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals((float)Math.sqrt(2.0f), result, 0.0001f);
    }

    @Test
    void testLargeNumber() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(1_000_000.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(1000.0f, result, 0.0001f);
    }

    @Test
    void testSmallPositiveNumber() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(0.0001f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(0.01f, result, 0.0001f);
    }

    @Test
    void testOne() throws Exception {
        Sqrt instance = new Sqrt();
        ExecutionContext context = setupContext(1.0f);

        instance.execute(context);

        float result = context.getStack().pop();
        assertEquals(1.0f, result, 0.0001f);
    }
}