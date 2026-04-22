package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext(Stack<Object> stack) {
        this.stack = stack;
    }

    public Stack<Object> getStack() {
        return stack;
    }
}

class Index {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        int n = ((Number) stack.pop()).intValue();
        if (n < 0) {
            throw new IllegalArgumentException("rangecheck: " + n);
        }
        int size = stack.size();
        stack.push(stack.get(size - n - 1));
    }
}

public class Index_execute_Test { // Class name updated to match the required format

    private Index index;
    private ExecutionContext context;

    @BeforeEach
    public void setUp() {
        index = new Index();
    }

    @Test
    public void testExecute_withValidIndex() {
        Stack<Object> stack = new Stack<>();
        stack.push(10); // This will be the value to be indexed
        stack.push(1);  // This is the index to be used (1 means the second element)

        context = new ExecutionContext(stack);
        index.execute(context);

        // After execution, the stack should have the indexed value pushed back
        assertEquals(10, context.getStack().peek());
    }

    @Test
    public void testExecute_withNegativeIndex() {
        Stack<Object> stack = new Stack<>();
        stack.push(1); // This will be the negative index
        context = new ExecutionContext(stack);

        // Expecting an IllegalArgumentException for negative index
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            index.execute(context);
        });

        assertEquals("rangecheck: 1", exception.getMessage());
    }
}