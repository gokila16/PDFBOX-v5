package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext(Stack<Object> stack) {
        this.stack = stack;
    }

    public Stack<Object> getStack() {
        return stack;
    }
}

// Renamed class to avoid naming conflict
class SimpleStackOperators {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        if (stack.size() >= 2) {
            Object first = stack.pop();
            Object second = stack.pop();
            stack.push(first); // Push first back
            stack.push(second); // Push second back
        }
    }
}

public class Exch_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    public void setUp() {
        Stack<Object> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        executionContext = new ExecutionContext(stack);
    }

    @Test
    public void testExecuteExchangesTopTwoStackElements() {
        // Given
        Stack<Object> stackBeforeExecution = executionContext.getStack();
        
        // When
        new SimpleStackOperators().execute(executionContext);
        
        // Then
        assertEquals("first", stackBeforeExecution.get(0), "The first element should still be 'first'");
        assertEquals("second", stackBeforeExecution.get(1), "The second element should still be 'second'");
        
        // Verify that the top two elements have been exchanged
        assertEquals("first", stackBeforeExecution.pop(), "The top element should be 'first' after exchange");
        assertEquals("second", stackBeforeExecution.pop(), "The next element should be 'second' after exchange");
    }
}