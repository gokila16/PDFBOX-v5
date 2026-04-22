package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Stack;
// This import is necessary to construct ExecutionContext as per the problem description.
// Assuming its package based on the test class's package and the method signature.
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; 

// The class under test is assumed to be 'Copy' based on the test class name 'Copy_execute_Test'.
// It is assumed to be in the same package as the test class and contains the 'execute' method.
public class Copy_execute_Test {

    @Test
    void testStringCopy() throws Exception {
        // This test now verifies the 'execute' method of the 'Copy' operator.
        // It tests copying a positive number of elements from the stack.
        Copy operator = new Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push(2); // n = 2, copy last 2 elements

        operator.execute(context);

        // Expected stack: A, B, C, B, C
        assertEquals(5, stack.size(), "Stack size should be 5 after copying 2 elements.");
        assertEquals("A", stack.get(0));
        assertEquals("B", stack.get(1));
        assertEquals("C", stack.get(2));
        assertEquals("B", stack.get(3));
        assertEquals("C", stack.get(4));
    }

    @Test
    void testIntegerCopy() throws Exception {
        // This test now verifies the 'execute' method of the 'Copy' operator.
        // It tests copying a different positive number of elements.
        Copy operator = new Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(1); // n = 1, copy last 1 element

        operator.execute(context);

        // Expected stack: 10, 20, 30, 30
        assertEquals(4, stack.size(), "Stack size should be 4 after copying 1 element.");
        assertEquals(10, stack.get(0));
        assertEquals(20, stack.get(1));
        assertEquals(30, stack.get(2));
        assertEquals(30, stack.get(3));
    }

    @Test
    void testStaticCopyMethod() throws Exception {
        // This test method name is misleading as 'execute' is not static.
        // However, per constraints, the method name cannot be changed.
        // This test now verifies various edge cases for the 'execute' method.
        Copy operator = new Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        // Test case 1: Copy 0 elements (n = 0)
        stack.push("X");
        stack.push("Y");
        stack.push(0); // n = 0

        operator.execute(context);

        // Expected stack: X, Y (no change)
        assertEquals(2, stack.size(), "Stack size should be 2 (no change) when n=0.");
        assertEquals("X", stack.get(0));
        assertEquals("Y", stack.get(1));

        // Test case 2: Empty stack, n=0
        stack.clear();
        stack.push(0); // n = 0
        operator.execute(context);
        assertEquals(0, stack.size(), "Stack should be empty when n=0 on an empty stack.");

        // Test case 3: n > stack size (should throw IndexOutOfBoundsException from subList)
        stack.clear();
        stack.push("A");
        stack.push(2); // n = 2, but only 1 element on stack
        assertThrows(IndexOutOfBoundsException.class, () -> operator.execute(context),
                "Should throw IndexOutOfBoundsException when n is greater than stack size.");

        // Test case 4: n is negative (should throw IndexOutOfBoundsException from subList)
        stack.clear();
        stack.push("A");
        stack.push("B");
        stack.push(-1); // n = -1
        assertThrows(IndexOutOfBoundsException.class, () -> operator.execute(context),
                "Should throw IndexOutOfBoundsException when n is negative.");

        // Test case 5: Non-Number on stack for n (should throw ClassCastException)
        stack.clear();
        stack.push("A");
        stack.push("B");
        stack.push("not a number"); // This will cause ClassCastException
        assertThrows(ClassCastException.class, () -> operator.execute(context),
                "Should throw ClassCastException if the popped element for n is not a Number.");
    }
}