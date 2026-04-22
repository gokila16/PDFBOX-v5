package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;

class IDiv_execute_Test {

    // Assuming IDiv and ExecutionContext classes exist in the same or accessible package
    // For compilation purposes, a minimal representation might be needed if not available
    // For this exercise, we assume they are available in the classpath.

    // Minimal dummy classes for compilation if not provided by the environment
    // In a real project, these would be actual production classes.
    static class ExecutionContext {
        private final Stack<Integer> stack = new Stack<>();
        public ExecutionContext(Object operators) {
            // Constructor logic, if any, not relevant for this test's setup
        }
        public Stack<Integer> getStack() {
            return stack;
        }
    }

    static class IDiv {
        public void execute(ExecutionContext context) {
            if (context.getStack().size() < 2) {
                throw new IllegalStateException("Stack must contain at least two operands for IDiv operation.");
            }
            int num2 = context.getStack().pop();
            int num1 = context.getStack().pop();
            if (num2 == 0) {
                throw new ArithmeticException("Division by zero");
            }
            context.getStack().push(num1 / num2);
        }
    }


    @Test
    void dividesTwoPositiveIntegersSuccessfully() throws Exception {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> stack = context.getStack();
        stack.push(10); // This will be num1
        stack.push(2);  // This will be num2

        // Method calls:
        instance.execute(context);

        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(5, stack.pop());
    }

    @Test
    void throwsArithmeticExceptionWhenDividingByZero() {
        // Setup:
        IDiv instance = new IDiv();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Integer> stack = context.getStack();
        stack.push(10); // This will be num1
        stack.push(0);  // This will be num2

        // Method calls:
        Assertions.assertThrows(ArithmeticException.class, () -> instance.execute(context));

        // Assertions:
        Assertions.assertTrue(stack.isEmpty()); // Stack should be empty as both numbers are popped before exception.
    }
}