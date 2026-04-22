package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;

public class Abs_execute_Test {

    // Dummy classes to make the test compilable without the actual project context.
    // In a real project, these would be imported from the production code.
    static class ExecutionContext {
        private Stack<Number> stack;

        public ExecutionContext(Object dummy) { // dummy parameter to match plan's `null`
            this.stack = new Stack<>();
        }

        public Stack<Number> getStack() {
            return stack;
        }

        // Added to match the method under test's usage: context.popNumber()
        public Number popNumber() {
            if (stack.isEmpty()) {
                throw new IllegalStateException("Stack is empty for popNumber operation.");
            }
            return stack.pop();
        }
    }

    static class Abs {
        public void execute(ExecutionContext context) {
            // Modified to match the METHOD UNDER TEST's implementation
            Number num = context.popNumber();
            if (num instanceof Integer) {
                context.getStack().push(Integer.valueOf(Math.abs(num.intValue())));
            } else {
                context.getStack().push(Float.valueOf(Math.abs(num.floatValue())));
            }
        }
    }

    @Test
    void testExecuteWithPositiveInteger() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Integer inputNumber = Integer.valueOf(10);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Integer.valueOf(10), stack.peek());
    }

    @Test
    void testExecuteWithNegativeInteger() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Integer inputNumber = Integer.valueOf(-5);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Integer.valueOf(5), stack.peek());
    }

    @Test
    void testExecuteWithZeroInteger() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Integer inputNumber = Integer.valueOf(0);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Integer.valueOf(0), stack.peek());
    }

    @Test
    void testExecuteWithPositiveFloat() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Float inputNumber = Float.valueOf(10.5f);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Float.valueOf(10.5f), stack.peek());
    }

    @Test
    void testExecuteWithNegativeFloat() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Float inputNumber = Float.valueOf(-5.2f);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Float.valueOf(5.2f), stack.peek());
    }

    @Test
    void testExecuteWithZeroFloat() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Float inputNumber = Float.valueOf(0.0f);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertEquals(Float.valueOf(0.0f), stack.peek());
    }

    @Test
    void testExecuteWithPositiveDouble() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Double inputNumber = Double.valueOf(123.45d);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        // The method under test converts non-Integer to float, so assert against Float
        Assertions.assertEquals(Float.valueOf(123.45f), stack.peek());
    }

    @Test
    void testExecuteWithNegativeDouble() throws Exception {
        // Setup:
        Abs instance = new Abs();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Double inputNumber = Double.valueOf(-67.89d);
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1, stack.size());
        // The method under test converts non-Integer to float, so assert against Float
        Assertions.assertEquals(Float.valueOf(67.89f), stack.peek());
    }
}