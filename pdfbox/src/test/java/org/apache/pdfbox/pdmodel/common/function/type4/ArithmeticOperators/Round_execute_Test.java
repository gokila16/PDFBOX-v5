package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;

// ASSUMPTION: The classes 'Round' and 'ExecutionContext' are defined elsewhere
// in the project and are accessible. Their minimal structure and behavior
// are inferred from the test plan's setup and method calls.
//
// For the test class to be compilable, these classes must exist.
// A minimal representation of their expected structure for compilation:
//
// public class Round {
//     public Round() { /* ... */ }
//     public void execute(ExecutionContext context) {
//         Number num = context.popNumber();
//         if (num instanceof Integer) {
//             context.getStack().push(num.intValue());
//         } else {
//             context.getStack().push((float)Math.round(num.doubleValue()));
//         }
//     }
// }
//
// public class ExecutionContext {
//     private java.util.Stack<Number> stack;
//     private Number nextNumberToPop; // Used for test setup
//
//     public ExecutionContext(Object operators) {
//         this.stack = new java.util.Stack<>();
//     }
//
//     public java.util.Stack<Number> getStack() {
//         return stack;
//     }
//
//     public void setNextNumberToPop(Number num) { // Method assumed by test plan
//         this.nextNumberToPop = num;
//     }
//
//     public Number popNumber() {
//         // In a real scenario, this would pop from an internal stack.
//         // For testing, it returns the pre-set value.
//         Number popped = this.nextNumberToPop;
//         this.nextNumberToPop = null; // Clear after "popping"
//         return popped;
//     }
// }

class Round_execute_Test {

    @Test
    void execute_pushesIntValue_whenPoppedNumberIsInteger() throws Exception {
        // Setup:
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Integer expectedNumber = Integer.valueOf(10);
        // ASSUMPTION: ExecutionContext provides a public method to set the next number to be popped.
        context.setNextNumberToPop(expectedNumber);
        java.util.Stack<Number> stack = context.getStack();

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(1, stack.size());
        assertTrue(stack.peek() instanceof Integer);
        assertEquals(expectedNumber.intValue(), ((Integer)stack.peek()).intValue());
    }

    @Test
    void execute_pushesRoundedFloatValue_whenPoppedNumberIsDouble_roundsUp() throws Exception {
        // Setup:
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Double inputNumber = Double.valueOf(10.6);
        // ASSUMPTION: ExecutionContext provides a public method to set the next number to be popped.
        context.setNextNumberToPop(inputNumber);
        java.util.Stack<Number> stack = context.getStack();
        float expectedFloat = (float)Math.round(inputNumber.doubleValue());

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(1, stack.size());
        assertTrue(stack.peek() instanceof Float);
        assertEquals(expectedFloat, ((Float)stack.peek()).floatValue(), 0.0001f);
    }

    @Test
    void execute_pushesRoundedFloatValue_whenPoppedNumberIsDouble_roundsDown() throws Exception {
        // Setup:
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Double inputNumber = Double.valueOf(10.4);
        // ASSUMPTION: ExecutionContext provides a public method to set the next number to be popped.
        context.setNextNumberToPop(inputNumber);
        java.util.Stack<Number> stack = context.getStack();
        float expectedFloat = (float)Math.round(inputNumber.doubleValue());

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(1, stack.size());
        assertTrue(stack.peek() instanceof Float);
        assertEquals(expectedFloat, ((Float)stack.peek()).floatValue(), 0.0001f);
    }

    @Test
    void execute_pushesRoundedFloatValue_whenPoppedNumberIsFloat() throws Exception {
        // Setup:
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Float inputNumber = Float.valueOf(5.2f);
        // ASSUMPTION: ExecutionContext provides a public method to set the next number to be popped.
        context.setNextNumberToPop(inputNumber);
        java.util.Stack<Number> stack = context.getStack();
        float expectedFloat = (float)Math.round(inputNumber.doubleValue());

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(1, stack.size());
        assertTrue(stack.peek() instanceof Float);
        assertEquals(expectedFloat, ((Float)stack.peek()).floatValue(), 0.0001f);
    }

    @Test
    void execute_pushesRoundedFloatValue_whenPoppedNumberIsLong() throws Exception {
        // Setup:
        Round instance = new Round();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Long inputNumber = Long.valueOf(100L);
        // ASSUMPTION: ExecutionContext provides a public method to set the next number to be popped.
        context.setNextNumberToPop(inputNumber);
        java.util.Stack<Number> stack = context.getStack();
        float expectedFloat = (float)Math.round(inputNumber.doubleValue());

        // Method calls:
        instance.execute(context);

        // Assertions:
        assertEquals(1, stack.size());
        assertTrue(stack.peek() instanceof Float);
        assertEquals(expectedFloat, ((Float)stack.peek()).floatValue(), 0.0001f);
    }
}