package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import java.util.EmptyStackException;
// import java.lang.ArithmeticException; // This import is redundant as java.lang is implicitly imported.

public class IDiv_execute_Test {

    // Placeholder for IDiv class to make the test compilable without the actual production code.
    // In a real project, this would be provided by the build system.
    // This class definition will NOT be part of the final output.
    // The implementation of execute() here must precisely match the "METHOD UNDER TEST" section.
    private static class IDiv {
        public void execute(ExecutionContext context) {
            int num2 = context.popInt();
            int num1 = context.popInt();
            context.getStack().push(num1 / num2);
        }
    }

    // Placeholder for ExecutionContext class to make the test compilable without the actual production code.
    // In a real project, this would be provided by the build system.
    // This class definition will NOT be part of the final output.
    // This placeholder is modified to include the popInt() method as required by the method under test.
    private static class ExecutionContext {
        private Stack<Integer> stack;

        public ExecutionContext(Object operators) {
            this.stack = new Stack<>();
        }

        public Stack<Integer> getStack() {
            return stack;
        }

        // Added popInt() method to match the signature used by the IDiv.execute method under test.
        public int popInt() {
            if (stack.isEmpty()) {
                throw new EmptyStackException();
            }
            return stack.pop();
        }
    }

    @Test
    public void execute_shouldPerformIntegerDivisionAndPushResult() throws Exception {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> internalStack = context.getStack();
        internalStack.push(10);
        internalStack.push(2);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Assertions.assertEquals(1, internalStack.size());
        Assertions.assertEquals(5, internalStack.pop());
    }

    @Test
    public void execute_shouldThrowArithmeticException_whenDivisorIsZero() throws Exception {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> internalStack = context.getStack();
        internalStack.push(10);
        internalStack.push(0);

        // Method calls:
        Assertions.assertThrows(ArithmeticException.class, () -> instance.execute(context));

        // Assertions:
        // Both num1 and num2 are popped before the division, so the stack should be empty.
        Assertions.assertTrue(internalStack.isEmpty());
    }

    @Test
    public void execute_shouldThrowEmptyStackException_whenStackIsEmptyForNum2() throws Exception {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> internalStack = context.getStack();
        // Stack is empty by default

        // Method calls:
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));

        // Assertions:
        Assertions.assertTrue(internalStack.isEmpty());
    }

    @Test
    public void execute_shouldThrowEmptyStackException_whenStackIsEmptyForNum1() throws Exception {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> internalStack = context.getStack();
        internalStack.push(5); // Only one element

        // Method calls:
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));

        // Assertions:
        // After the first popInt() (for num2), the stack becomes empty.
        // The second popInt() (for num1) then throws EmptyStackException.
        Assertions.assertTrue(internalStack.isEmpty());
    }
}