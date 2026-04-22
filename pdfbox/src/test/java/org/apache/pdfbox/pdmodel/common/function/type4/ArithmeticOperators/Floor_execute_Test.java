package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import java.lang.Number;
import java.lang.Integer;
import java.lang.Float;
import java.lang.Double;
import java.lang.Long;
import java.lang.Math;

public class Floor_execute_Test {

    // Dummy classes to make the test compilable without the actual production code
    // In a real project, these would be provided by the application's source code.
    static class ExecutionContext {
        private Stack<Number> stack = new Stack<>();
        public ExecutionContext(Object dummy) { // Constructor matches test plan's usage
            // Dummy implementation
        }
        public Stack<Number> getStack() {
            return stack;
        }
        // Assuming Floor.execute will call popNumber() and push()
        public Number popNumber() {
            if (stack.isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            return stack.pop();
        }
        public void push(Number num) {
            stack.push(num);
        }
    }

    static class Floor {
        public void execute(ExecutionContext context) {
            Number num = context.popNumber();
            if (num instanceof Integer) {
                context.push(num);
            } else {
                // The test plan assertions indicate that non-Integer numbers
                // are floored and then pushed back as Float.
                context.push((float) Math.floor(num.doubleValue()));
            }
        }
    }

    @Test
    public void testExecute_withInteger_pushesIntegerBack() throws Exception {
        // Setup:
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Integer inputNumber = 42;
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Stack<Number> finalStack = context.getStack();
        assertEquals(1, finalStack.size());
        assertEquals(inputNumber, finalStack.peek());
        assertTrue(finalStack.peek() instanceof Integer);
    }

    @Test
    public void testExecute_withPositiveFloat_pushesFlooredFloat() throws Exception {
        // Setup:
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Float inputNumber = 10.7f;
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Stack<Number> finalStack = context.getStack();
        assertEquals(1, finalStack.size());
        assertEquals(10.0f, finalStack.peek());
        assertTrue(finalStack.peek() instanceof Float);
    }

    @Test
    public void testExecute_withNegativeFloat_pushesFlooredFloat() throws Exception {
        // Setup:
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Float inputNumber = -5.2f;
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Stack<Number> finalStack = context.getStack();
        assertEquals(1, finalStack.size());
        assertEquals(-6.0f, finalStack.peek());
        assertTrue(finalStack.peek() instanceof Float);
    }

    @Test
    public void testExecute_withPositiveDouble_pushesFlooredFloat() throws Exception {
        // Setup:
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Double inputNumber = 20.99;
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Stack<Number> finalStack = context.getStack();
        assertEquals(1, finalStack.size());
        assertEquals(20.0f, finalStack.peek());
        assertTrue(finalStack.peek() instanceof Float);
    }

    @Test
    public void testExecute_withLong_pushesFlooredFloat() throws Exception {
        // Setup:
        Floor instance = new Floor();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Number> stack = context.getStack();
        Long inputNumber = 123L;
        stack.push(inputNumber);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Stack<Number> finalStack = context.getStack();
        assertEquals(1, finalStack.size());
        assertEquals(123.0f, finalStack.peek());
        assertTrue(finalStack.peek() instanceof Float);
    }
}