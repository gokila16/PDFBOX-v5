package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import java.util.EmptyStackException;
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Exch; // Corrected import path for Exch
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Added import for Operators

public class Exch_execute_Test {

    @Test
    void execute_twoElements_swapsTopTwoElements() throws Exception {
        // Setup:
        Exch instance = new Exch();
        // Cast null to Operators as per error message and constraint 7.
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push("element1");
        stack.push("element2");
        stack.push("element3");

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(3, stack.size());
        assertEquals("element2", stack.pop());
        assertEquals("element3", stack.pop());
        assertEquals("element1", stack.pop());
    }

    @Test
    void execute_emptyStack_throwsEmptyStackExceptionOnFirstPop() {
        // Setup:
        Exch instance = new Exch();
        // Cast null to Operators as per error message and constraint 7.
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        // Stack is empty by default

        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));

        // Assertions:
        assertEquals(0, stack.size());
    }

    @Test
    void execute_oneElementStack_throwsEmptyStackExceptionOnSecondPop() {
        // Setup:
        Exch instance = new Exch();
        // Cast null to Operators as per error message and constraint 7.
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push("singleElement");

        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));

        // Assertions:
        assertEquals(0, stack.size());
    }
}