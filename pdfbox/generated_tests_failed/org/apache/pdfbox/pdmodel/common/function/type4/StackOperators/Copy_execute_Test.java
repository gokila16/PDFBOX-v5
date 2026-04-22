package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
// The import below is removed because the simple name 'StackOperators' clashes with the last component of the current package name.
// The fully qualified name will be used directly where needed.
// import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Copy_execute_Test {

    @Test
    void copiesNItemsWhenNIsPositiveAndStackHasEnoughElements() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push("D");
        stack.push(Integer.valueOf(3));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Assertions.assertEquals(7, stack.size());
        Assertions.assertEquals("D", stack.pop());
        Assertions.assertEquals("C", stack.pop());
        Assertions.assertEquals("B", stack.pop());
        Assertions.assertEquals("D", stack.pop());
        Assertions.assertEquals("C", stack.pop());
        Assertions.assertEquals("B", stack.pop());
        Assertions.assertEquals("A", stack.pop());
    }

    @Test
    void doesNothingWhenNIsZero() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push(Integer.valueOf(0));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Assertions.assertEquals(3, stack.size());
        Assertions.assertEquals("C", stack.pop());
        Assertions.assertEquals("B", stack.pop());
        Assertions.assertEquals("A", stack.pop());
    }

    @Test
    void doesNothingWhenNIsNegative() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        stack.push(Integer.valueOf(-2));

        // Method calls:
        instance.execute(context);

        // Assertions:
        Assertions.assertEquals(3, stack.size());
        Assertions.assertEquals("C", stack.pop());
        Assertions.assertEquals("B", stack.pop());
        Assertions.assertEquals("A", stack.pop());
    }

    @Test
    void throwsEmptyStackExceptionWhenStackIsEmpty() {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Stack is empty

        // Method calls:
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    void throwsClassCastExceptionWhenPoppedElementIsNotNumber() {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("A");
        stack.push("B");
        stack.push("hello");

        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }

    @Test
    void throwsIndexOutOfBoundsExceptionWhenNIsGreaterThanRemainingStackSize() {
        // Setup:
        org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy instance = new org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Copy();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push("A");
        stack.push("B");
        stack.push(Integer.valueOf(3));

        // Method calls:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.execute(context));
    }
}