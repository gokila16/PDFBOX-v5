package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.lang.IllegalArgumentException;
import java.lang.ArrayIndexOutOfBoundsException;
import java.lang.Object;
import java.lang.Number;

public class Index_execute_Test {

    // The mock ExecutionContext and Index classes have been removed as per the instruction:
    // "Mock ExecutionContext and Index classes for compilation purposes within the test environment.
    // These are NOT part of the output and are assumed to exist in the production code.
    // The actual production classes would be in the same package."
    // By removing them, the test will now correctly refer to the production classes
    // 'Index' and 'ExecutionContext' which are expected to be in the same package.

    @Test
    void testThrowsIllegalArgumentExceptionWhenNIsNegative() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(20);
        stack.push(-1); // This will be 'n'
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }

    @Test
    void testPushesCorrectElementWhenNIsValidAndPositive() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(1); // This will be 'n'
        instance.execute(context);
        Assertions.assertEquals(5, stack.size());
        Assertions.assertEquals(30, stack.peek()); // stack.get(size - n - 1) = stack.get(4 - 1 - 1) = stack.get(2) = 30
    }

    @Test
    void testPushesCorrectElementWhenNIsZero() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(0); // This will be 'n'
        instance.execute(context);
        Assertions.assertEquals(5, stack.size());
        Assertions.assertEquals(40, stack.peek()); // stack.get(4 - 0 - 1) = stack.get(3) = 40
    }

    @Test
    void testThrowsArrayIndexOutOfBoundsExceptionWhenNIsTooLarge() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(20);
        stack.push(3); // This will be 'n'. Stack size before pop is 2. size - n - 1 = 2 - 3 - 1 = -2.
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.execute(context));
    }
}