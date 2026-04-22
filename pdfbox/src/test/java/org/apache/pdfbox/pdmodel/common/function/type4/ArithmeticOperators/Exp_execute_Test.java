package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class Exp_execute_Test {

    @Test
    public void execute_happyPath_positiveNumbers() throws Exception {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(2.0f); // base
        stack.push(3.0f); // exponent
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertEquals(8.0f, stack.pop());
    }

    @Test
    public void execute_happyPath_negativeExponent() throws Exception {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(2.0f); // base
        stack.push(-1.0f); // exponent
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertEquals(0.5f, stack.pop(), 0.0001f);
    }

    @Test
    public void execute_happyPath_zeroExponent() throws Exception {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(5.0f); // base
        stack.push(0.0f); // exponent
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertEquals(1.0f, stack.pop());
    }

    @Test
    public void execute_happyPath_zeroBase() throws Exception {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(0.0f); // base
        stack.push(2.0f); // exponent
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertEquals(0.0f, stack.pop());
    }

    @Test
    public void execute_emptyStack_throwsExceptionForExp() {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        // Stack is empty by default
        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        // Exception is thrown as asserted.
    }

    @Test
    public void execute_singleNumberStack_throwsExceptionForBase() {
        // Setup:
        Exp instance = new Exp();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(3.0f); // Only exponent is pushed
        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        // Exception is thrown as asserted.
        assertTrue(stack.isEmpty()); // Stack should be empty after the first pop and second pop fails.
    }
}