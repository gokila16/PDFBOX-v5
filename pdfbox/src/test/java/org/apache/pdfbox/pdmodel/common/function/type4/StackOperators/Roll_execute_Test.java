package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;
import java.util.Stack;

// Assuming ExecutionContext is located in org.apache.pdfbox.pdmodel.common.function.type4
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Roll_execute_Test {

    // The 'Roll' class is assumed to be the operator containing the 'execute' method,
    // and it is assumed to have a default constructor for instantiation in tests.

    @Test
    void testExecute_jIsZero_noChange() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push(10); // Item 1 (bottom)
        stack.push(20); // Item 2
        stack.push(30); // Item 3 (top)
        stack.push(3);  // n = 3
        stack.push(0);  // j = 0

        rollOperator.execute(context);

        assertEquals(3, stack.size());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }

    @Test
    void testExecute_nIsNegative_throwsException() {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push(10); // Item 1
        stack.push(-1); // n = -1
        stack.push(1);  // j = 1

        assertThrows(IllegalArgumentException.class, () -> {
            rollOperator.execute(context);
        });
    }

    @Test
    void testExecute_positiveRoll_jLessThanN() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // bottom
        stack.push("B");
        stack.push("C");
        stack.push("D"); // top
        stack.push(4); // n = 4
        stack.push(2); // j = 2 (roll top 2 items to bottom of n items)

        rollOperator.execute(context);

        // Original stack (bottom to top): [A, B, C, D]
        // n=4, j=2: Top 2 items (C, D) move to the bottom of the 4 items.
        // Remaining 2 items (A, B) move to the top.
        // Expected stack (bottom to top): [C, D, A, B]
        assertEquals(4, stack.size());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertEquals("D", stack.pop());
        assertEquals("C", stack.pop());
    }

    @Test
    void testExecute_negativeRoll_jLessThanZero() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // bottom
        stack.push("B");
        stack.push("C");
        stack.push("D"); // top
        stack.push(4);  // n = 4
        stack.push(-2); // j = -2 (roll bottom 2 items of n items to top)

        rollOperator.execute(context);

        // According to PostScript spec, negative j is equivalent to (j mod n) + n.
        // For n=4, j=-2, this is equivalent to j=2.
        // So, the behavior should be the same as testExecute_positiveRoll_jLessThanN.
        // Expected stack (bottom to top): [C, D, A, B]
        assertEquals(4, stack.size());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertEquals("D", stack.pop());
        assertEquals("C", stack.pop());
    }

    @Test
    void testExecute_positiveRoll_jEqualsN() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // bottom
        stack.push("B");
        stack.push("C"); // top
        stack.push(3); // n = 3
        stack.push(3); // j = 3

        rollOperator.execute(context);

        // Rolling by n positions should result in no change.
        // Expected stack (bottom to top): [A, B, C]
        assertEquals(3, stack.size());
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
    }

    @Test
    void testExecute_positiveRoll_jGreaterThanN_stackSizeChanges() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // bottom
        stack.push("B");
        stack.push("C");
        stack.push("D"); // top
        stack.push(2); // n = 2 (only top 2 items are considered for roll)
        stack.push(3); // j = 3 (but implementation pops j items)

        rollOperator.execute(context);

        // The implementation pops 'j' items (D, C, B) and then pushes them back.
        // The 'n' parameter only affects the 'n1' calculation for 'moved' items.
        // Since n=2, j=3, n1 = n-j = 2-3 = -1. The 'moved' loop doesn't run.
        // So, only 'j' items are popped and pushed back.
        // Original stack (bottom to top): [A, B, C, D]
        // Pops D, C, B. Stack: [A]
        // rolled: [B, C, D] (from addFirst)
        // stack.addAll(rolled) -> stack: [B, C, D]
        // Expected stack (bottom to top): [B, C, D]
        assertEquals(3, stack.size());
        assertEquals("D", stack.pop());
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
    }

    @Test
    void testExecute_negativeRoll_jMoreNegativeThanN_stackSizeChanges() throws Exception {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // bottom
        stack.push("B");
        stack.push("C");
        stack.push("D"); // top
        stack.push(2);  // n = 2
        stack.push(-3); // j = -3

        rollOperator.execute(context);

        // Similar to j > n, the implementation pops |j| items.
        // n=2, j=-3, n1 = n+j = 2+(-3) = -1. The 'moved' loop doesn't run.
        // Only 'j' items are popped and pushed back.
        // Original stack (bottom to top): [A, B, C, D]
        // Pops D, C, B. Stack: [A]
        // rolled: [B, C, D] (from addFirst)
        // stack.addAll(rolled) -> stack: [B, C, D]
        // Expected stack (bottom to top): [B, C, D]
        assertEquals(3, stack.size());
        assertEquals("D", stack.pop());
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
    }

    @Test
    void testExecute_emptyStack_throwsEmptyStackException() {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        // Stack is empty

        assertThrows(java.util.EmptyStackException.class, () -> {
            rollOperator.execute(context);
        });
    }

    @Test
    void testExecute_notEnoughElementsForN_throwsEmptyStackException() {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push("A"); // Only one item
        stack.push(2); // n = 2 (expects 2 items for rolling)
        stack.push(1); // j = 1

        // After popping j (1) and n (2), the stack has "A".
        // The method then tries to pop 'n' items (2 items) for rolling.
        // This will cause an EmptyStackException.
        assertThrows(java.util.EmptyStackException.class, () -> {
            rollOperator.execute(context);
        });
    }

    @Test
    void testExecute_notEnoughElementsForJ_throwsEmptyStackException() {
        Roll rollOperator = new Roll();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();

        stack.push(1); // n = 1
        // Stack has only 1 element, but it needs to pop j and n.
        // It will pop n (1). Then try to pop j.
        // This will cause an EmptyStackException.
        assertThrows(java.util.EmptyStackException.class, () -> {
            rollOperator.execute(context);
        });
    }
}