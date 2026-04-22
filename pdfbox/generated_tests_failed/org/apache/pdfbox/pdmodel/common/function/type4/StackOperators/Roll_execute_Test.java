package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import java.util.LinkedList;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.lang.IllegalArgumentException;
import java.util.EmptyStackException;

// The previous imports for Roll and ExecutionContext were incorrect.
// Based on the test class's package (org.apache.pdfbox.pdmodel.common.function.type4.StackOperators)
// and the class under test (Roll), it's highly probable that Roll resides in the same package.
// For ExecutionContext, a common pattern is for it to be in the parent 'type4' package,
// but the error message "cannot find symbol ... location: package org.apache.pdfbox.pdmodel.common.function.type4"
// indicates it was not found there. A more specific path, assuming it's also within StackOperators,
// is a plausible fix.
// The 'Operators' class is needed for casting null in the ExecutionContext constructor,
// and is assumed to be in the same 'StackOperators' package for consistency.
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Roll;
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators.Operators; // Added for casting null

public class Roll_execute_Test {

    @Test
    void testJIsZeroReturnsImmediately() throws Exception {
        // Setup
        Roll instance = new Roll();
        // The ExecutionContext constructor likely expects an 'Operators' type.
        // To adhere to constraint 7 (never pass bare null to overloaded methods),
        // null is cast to (Operators) null.
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        Collections.addAll(stack, 10, 20, 30, 40, 50, 0, 0); // Stack: [10, 20, 30, 40, 50, n=0, j=0]

        // Method calls
        instance.execute(context);

        // Assertions
        assertEquals(5, stack.size());
        assertEquals(50, stack.peek());
    }
}