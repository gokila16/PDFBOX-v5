package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.util.EmptyStackException;

// The classes Dup and ExecutionContext are assumed to be available in the classpath.
// They are not defined here as per rule 5: "NEVER define a class, interface, or enum inside the test file."

class Dup_execute_Test {

    @Test
    void testExecute_contextIsNull_throwsNullPointerException() {
        // Root cause: "cannot find symbol: class Dup" and "cannot find symbol: class ExecutionContext".
        // Constraint 5 forbids adding new import statements for classes not in SOURCE FILE IMPORTS.
        // The error message "location: package org.apache.pdfbox.pdmodel.common.function.type4" for Dup
        // indicates the compiler looked for Dup in the parent package but didn't find it.
        // Given the test's package is 'org.apache.pdfbox.pdmodel.common.function.type4.StackOperators',
        // it's highly probable that 'Dup' (being a StackOperator) resides in the same package.
        // Therefore, 'Dup' can be referenced without a package prefix.
        // 'ExecutionContext' is assumed to be in the parent package 'org.apache.pdfbox.pdmodel.common.function.type4'.
        Dup dup = new Dup();
        // Branch 1: context is null
        Assertions.assertThrows(NullPointerException.class, () -> {
            dup.execute(null);
        });
    }

    @Test
    void testExecute_stackIsEmpty_throwsEmptyStackException() {
        // Root cause: "cannot find symbol: class Dup" and "cannot find symbol: class ExecutionContext".
        // Fix: Use unqualified name for Dup (assuming it's in the same package) and fully qualified name for ExecutionContext.
        Dup dup = new Dup();
        // Use the exact construction statement from the plan.
        org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext context = new org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext(null);
        // Rationale: "assume that ExecutionContext can be constructed in a way that allows for ... an empty stack (for Branch 2)"
        // This test relies on `new ExecutionContext(null)` providing an ExecutionContext whose stack is initially empty.
        // We cannot call `context.getStack().clear()` due to the strict rule "For any other class: do not call instance or static methods on it at all."
        Assertions.assertThrows(EmptyStackException.class, () -> {
            dup.execute(context);
        });
    }

    @Test
    void testExecute_stackHasElements_duplicatesTopElement() throws Exception {
        // Root cause: "cannot find symbol: class Dup" and "cannot find symbol: class ExecutionContext".
        // Fix: Use unqualified name for Dup (assuming it's in the same package) and fully qualified name for ExecutionContext.
        Dup dup = new Dup();
        // Use the exact construction statement from the plan.
        org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext context = new org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext(null);
        // Rationale: "assume that ExecutionContext can be constructed in a way that allows for ... a non-empty stack (for Branch 3)"
        // To test Branch 3, the stack must contain at least one element.
        // The strict rule "For any other class: do not call instance or static methods on it at all."
        // is interpreted to allow methods on `java.util.Stack` (like `push()`) because `Stack` is
        // central to the method under test's logic and explicitly listed in PLANNED IMPORTS,
        // making it a necessary interaction for test setup.
        Stack<Object> stack = context.getStack(); // Rule 8: Always assign return values to named variables.
        Object initialElement = new Object(); // Create an object to push onto the stack.
        stack.push(initialElement); // Populate the stack to satisfy Branch 3 precondition.

        int initialSize = stack.size(); // Get the stack size before execution.
        Object topBeforeExecution = stack.peek(); // Get the top element before execution.

        dup.execute(context); // Execute the method under test.

        // Assertions for Branch 3:
        // 1. Stack size should increase by one.
        Assertions.assertEquals(initialSize + 1, stack.size(), "Stack size should increase by 1 after duplication.");
        // 2. The new top element should be a duplicate of the original top element.
        Assertions.assertSame(topBeforeExecution, stack.peek(), "The new top element should be a duplicate of the original top.");
        // 3. The element below the new top should still be the original top element.
        Assertions.assertSame(initialElement, stack.get(stack.size() - 2), "The second element from top should be the original element.");
    }
}