package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import org.junit.jupiter.api.*;
import java.util.Stack;
import java.util.EmptyStackException;

public class Eq_execute_Test {

    // Dummy classes to make the test compilable.
    // In a real scenario, these would be provided by the project.
    static class ExecutionContext {
        private Stack<Object> stack;

        public ExecutionContext(Object someParameter) {
            this.stack = new Stack<>();
        }

        public Stack<Object> getStack() {
            return stack;
        }
    }

    static class Eq {
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object op2 = stack.pop(); // Branch 1
            Object op1 = stack.pop(); // Branch 2
            stack.push(op1.equals(op2));
        }
    }

    @Test
    void executesSuccessfullyWithTwoEqualOperands() throws Exception {
        // Scenario: The stack contains two equal objects, `execute` pops them, `isEqual` implicitly returns true, and `true` is pushed back onto the stack.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Eq instance = new Eq();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("value");
        stack.push("value");
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertTrue((Boolean) stack.pop());
    }

    @Test
    void executesSuccessfullyWithTwoUnequalOperands() throws Exception {
        // Scenario: The stack contains two unequal objects, `execute` pops them, `isEqual` implicitly returns false, and `false` is pushed back onto the stack.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Eq instance = new Eq();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("value1");
        stack.push("value2");
        // Method calls:
        instance.execute(context);
        // Assertions:
        assertEquals(1, stack.size());
        assertFalse((Boolean) stack.pop());
    }

    @Test
    void throwsEmptyStackExceptionWhenOnlyOneOperandOnStack() {
        // Scenario: The stack contains only one object, `execute` successfully pops the first operand (`op2`) but throws `EmptyStackException` when attempting to pop the second operand (`op1`).
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Eq instance = new Eq();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("value");
        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        assertEquals(0, stack.size());
    }

    @Test
    void throwsEmptyStackExceptionWhenStackIsEmpty() {
        // Scenario: The stack is empty, `execute` throws `EmptyStackException` immediately when attempting to pop the first operand (`op2`).
        // Covers branches: Branch 1
        // Setup:
        Eq instance = new Eq();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Stack is initially empty
        // Method calls:
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
        // Assertions:
        assertEquals(0, stack.size());
    }
}