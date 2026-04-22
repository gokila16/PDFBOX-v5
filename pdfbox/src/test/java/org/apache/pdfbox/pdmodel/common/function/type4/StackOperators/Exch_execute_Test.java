package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.Stack;

// These imports are assumed to be implicitly allowed due to the "HOW TO CONSTRUCT EACH INPUT" section
// for ExecutionContext and Operators, despite not being in SOURCE FILE IMPORTS.
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators;

public class Exch_execute_Test {

    @Test
    void testExecuteSwapsTopTwoElements() throws Exception {
        // Receiver (declaring class instance): Exch instance = new Exch();
        Exch exch = new Exch();

        // Parameter 1: ExecutionContext context
        // Construction: ExecutionContext context = new ExecutionContext(/* Operators */null);
        ExecutionContext context = new ExecutionContext((Operators)null);
        Stack<Object> stack = context.getStack();

        Object obj1 = "first";
        Object obj2 = "second";
        stack.push(obj1);
        stack.push(obj2);

        assertEquals(2, stack.size(), "Stack should have two elements initially");
        assertEquals(obj2, stack.peek(), "Top element should be obj2 initially");

        exch.execute(context);

        assertEquals(2, stack.size(), "Stack size should remain two after execute");
        Object popped1 = stack.pop();
        Object popped2 = stack.pop();

        assertEquals(obj1, popped1, "First popped element should be obj1 (swapped)");
        assertEquals(obj2, popped2, "Second popped element should be obj2 (swapped)");
    }

    @Test
    void testExecuteWithEmptyStackThrowsException() throws Exception {
        Exch exch = new Exch();
        ExecutionContext context = new ExecutionContext((Operators)null);
        
        assertThrows(java.util.EmptyStackException.class, () -> {
            exch.execute(context);
        }, "Executing with an empty stack should throw EmptyStackException");
    }

    @Test
    void testExecuteWithOneElementStackThrowsException() throws Exception {
        Exch exch = new Exch();
        ExecutionContext context = new ExecutionContext((Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push("one");

        assertThrows(java.util.EmptyStackException.class, () -> {
            exch.execute(context);
        }, "Executing with one element on stack should throw EmptyStackException");
    }
}