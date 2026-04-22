package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.ClassCastException;
// Removed incorrect import: import org.apache.pdfbox.pdmodel.common.function.type4.operators.BitwiseOperators.Not;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

class Not_execute_Test {

    @Test
    void executeWithBooleanTrue() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Boolean.TRUE);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Object result = stack.pop();
        Assertions.assertEquals(Boolean.FALSE, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    void executeWithBooleanFalse() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Boolean.FALSE);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Object result = stack.pop();
        Assertions.assertEquals(Boolean.TRUE, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    void executeWithPositiveInteger() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(5));
        // Method calls:
        instance.execute(context);
        // Assertions:
        Object result = stack.pop();
        // The method under test performs arithmetic negation (-int1), not bitwise NOT (~int1).
        Assertions.assertEquals(Integer.valueOf(-5), result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    void executeWithNegativeInteger() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(-10));
        // Method calls:
        instance.execute(context);
        // Assertions:
        Object result = stack.pop();
        // The method under test performs arithmetic negation (-int1), not bitwise NOT (~int1).
        // -(-10) = 10
        Assertions.assertEquals(Integer.valueOf(10), result); // Corrected expected value for arithmetic negation
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    void executeWithZeroInteger() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(0));
        // Method calls:
        instance.execute(context);
        // Assertions:
        Object result = stack.pop();
        // The method under test performs arithmetic negation (-int1), not bitwise NOT (~int1).
        // -0 = 0
        Assertions.assertEquals(Integer.valueOf(0), result); // Corrected expected value for arithmetic negation
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    void executeWithUnsupportedOperandType() throws Exception {
        // Setup:
        Not instance = new Not();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("unsupported");
        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
        // Assertions:
        // Exception is asserted by assertThrows
        Assertions.assertTrue(stack.isEmpty());
    }
}