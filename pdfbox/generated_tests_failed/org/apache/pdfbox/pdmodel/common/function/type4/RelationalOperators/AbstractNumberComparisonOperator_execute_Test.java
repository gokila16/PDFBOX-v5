package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.util.EmptyStackException;
import java.lang.ClassCastException;

// The previous imports for AbstractNumberComparisonOperator and ExecutionContext were incorrect
// or not allowed by constraint 5 (not in SOURCE FILE IMPORTS).
// Assuming AbstractNumberComparisonOperator and ExecutionContext are in the same package
// as this test class, they do not need explicit imports.

// Assuming a minimal ExecutionContext class exists in the classpath for compilation.
// This class is not defined here as per Rule 5.
// Example structure for compilation context (not part of output):
// class ExecutionContext {
//     private Stack<Object> stack = new Stack<>();
//     public ExecutionContext(Object operators) {} // This comment was misleading, actual type is Operators
//     public Stack<Object> getStack() { return stack; }
// }

public class AbstractNumberComparisonOperator_execute_Test {

    // Concrete subclass for testing where compare returns true
    private static class TrueComparisonOperator extends AbstractNumberComparisonOperator {
        @Override // Corrected access modifier from protected to public to match supertype's method visibility
        public boolean compare(Number op1, Number op2) {
            // This implementation is for testing purposes, ensuring the 'compare' method
            // returns true when expected by the test scenario.
            return true;
        }
    }

    // Concrete subclass for testing where compare returns false
    private static class FalseComparisonOperator extends AbstractNumberComparisonOperator {
        @Override // Corrected access modifier from protected to public to match supertype's method visibility
        public boolean compare(Number op1, Number op2) {
            // This implementation is for testing purposes, ensuring the 'compare' method
            // returns false when expected by the test scenario.
            return false;
        }
    }

    @Test
    public void testExecuteWithTwoNumbersAndCompareReturnsTrue() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        // as indicated by the compiler error, using its fully qualified name because it's not importable.
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(5);
        AbstractNumberComparisonOperator operator = new TrueComparisonOperator();

        // Method calls:
        operator.execute(context);

        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertTrue((Boolean) stack.pop());
    }

    @Test
    public void testExecuteWithTwoNumbersAndCompareReturnsFalse() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push(5);
        stack.push(10);
        AbstractNumberComparisonOperator operator = new FalseComparisonOperator();

        // Method calls:
        operator.execute(context);

        // Assertions:
        Assertions.assertEquals(1, stack.size());
        Assertions.assertFalse((Boolean) stack.pop());
    }

    @Test
    public void testExecuteWithEmptyStackThrowsEmptyStackExceptionForOp2() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack(); // Stack is empty
        AbstractNumberComparisonOperator operator = new TrueComparisonOperator(); // Concrete instance needed

        // Method calls:
        Assertions.assertThrows(EmptyStackException.class, () -> operator.execute(context));

        // Assertions:
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecuteWithSingleElementStackThrowsEmptyStackExceptionForOp1() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push(10); // This will be popped as op2
        AbstractNumberComparisonOperator operator = new TrueComparisonOperator(); // Concrete instance needed

        // Method calls:
        Assertions.assertThrows(EmptyStackException.class, () -> operator.execute(context));

        // Assertions:
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecuteWithOp1NotNumberThrowsClassCastException() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push("not a number"); // This will be op1
        stack.push(5); // This will be op2
        AbstractNumberComparisonOperator operator = new TrueComparisonOperator(); // Concrete instance needed

        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> operator.execute(context));

        // Assertions:
        Assertions.assertEquals(0, stack.size());
    }

    @Test
    public void testExecuteWithOp2NotNumberThrowsClassCastException() throws Exception {
        // Setup:
        // Cast null to the expected type 'org.apache.pdfbox.pdmodel.common.function.type4.Operators'
        ExecutionContext context = new ExecutionContext((org.apache.pdfbox.pdmodel.common.function.type4.Operators)null);
        Stack<Object> stack = context.getStack();
        stack.push(10); // This will be op1
        stack.push("not a number"); // This will be op2
        AbstractNumberComparisonOperator operator = new TrueComparisonOperator(); // Concrete instance needed

        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> operator.execute(context));

        // Assertions:
        Assertions.assertEquals(0, stack.size());
    }
}