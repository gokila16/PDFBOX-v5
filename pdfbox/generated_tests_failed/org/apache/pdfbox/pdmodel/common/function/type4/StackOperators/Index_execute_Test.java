package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import java.util.EmptyStackException;
import java.lang.ClassCastException;
import java.lang.IndexOutOfBoundsException;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Index; // Corrected import for Index
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Added import for Operators, as required by ExecutionContext constructor

public class Index_execute_Test {

    @Test
    public void execute_NegativeN_ThrowsIllegalArgumentException() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext((Operators) null); // Corrected argument type
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10));
        stack.push(Integer.valueOf(-5)); // The 'n' value
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }

    @Test
    public void execute_ValidN_CopiesElementToTop() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext((Operators) null); // Corrected argument type
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10)); // Index 0
        stack.push(Integer.valueOf(20)); // Index 1 (this element should be copied)
        stack.push(Integer.valueOf(30)); // Index 2
        stack.push(Integer.valueOf(1)); // The 'n' value (copy element at index 1)
        instance.execute(context);
        Assertions.assertEquals(Integer.valueOf(20), stack.peek());
        Assertions.assertEquals(4, stack.size()); // Original 3 elements + 1 copied element
    }

    @Test
    public void execute_EmptyStack_ThrowsEmptyStackException() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext((Operators) null); // Corrected argument type
        Stack<Object> stack = context.getStack(); // Stack is empty
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    public void execute_NonNumberOnStack_ThrowsClassCastException() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext((Operators) null); // Corrected argument type
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10));
        stack.push("not a number"); // This will be popped as 'n'
        Assertions.assertThrows(ClassCastException.class, () -> instance.execute(context));
    }

    @Test
    public void execute_NLeadsToIndexOutOfBoundsException() throws Exception {
        Index instance = new Index();
        ExecutionContext context = new ExecutionContext((Operators) null); // Corrected argument type
        Stack<Object> stack = context.getStack();
        stack.push(Integer.valueOf(10)); // Index 0
        stack.push(Integer.valueOf(20)); // Index 1
        stack.push(Integer.valueOf(3)); // The 'n' value. After pop, stack size is 2. Index calculation: 2 - 3 - 1 = -2.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.execute(context));
    }
}