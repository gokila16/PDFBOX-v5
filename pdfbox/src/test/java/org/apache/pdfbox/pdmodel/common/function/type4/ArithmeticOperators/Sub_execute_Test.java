package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Sub_execute_Test {

    // Assuming Sub and ExecutionContext classes are available in the classpath
    // and their constructors/methods match the usage in the test plan.

    @Test
    void subtractIntegersResultFitsInteger() throws Exception {
        // Setup:
        Sub instance = new Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(5);
        stack.push(3);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Stack<Object> resultStack = context.getStack();
        assertEquals(1, resultStack.size());
        assertEquals(2, resultStack.pop());
    }

    @Test
    void subtractIntegersResultUnderflowsInteger() throws Exception {
        // Setup:
        Sub instance = new Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.MIN_VALUE);
        stack.push(1);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Stack<Object> resultStack = context.getStack();
        assertEquals(1, resultStack.size());
        assertEquals((float) (Integer.MIN_VALUE - 1L), resultStack.pop());
    }

    @Test
    void subtractIntegersResultOverflowsInteger() throws Exception {
        // Setup:
        Sub instance = new Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(Integer.MAX_VALUE);
        stack.push(-1);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Stack<Object> resultStack = context.getStack();
        assertEquals(1, resultStack.size());
        assertEquals((float) (Integer.MAX_VALUE + 1L), resultStack.pop());
    }

    @Test
    void subtractMixedTypesOneFloat() throws Exception {
        // Setup:
        Sub instance = new Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(5);
        stack.push(3.5f);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Stack<Object> resultStack = context.getStack();
        assertEquals(1, resultStack.size());
        assertEquals(1.5f, resultStack.pop());
    }

    @Test
    void subtractMixedTypesBothFloats() throws Exception {
        // Setup:
        Sub instance = new Sub();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(5.5f);
        stack.push(3.0f);

        // Method calls:
        instance.execute(context);

        // Assertions:
        Stack<Object> resultStack = context.getStack();
        assertEquals(1, resultStack.size());
        assertEquals(2.5f, resultStack.pop());
    }
}