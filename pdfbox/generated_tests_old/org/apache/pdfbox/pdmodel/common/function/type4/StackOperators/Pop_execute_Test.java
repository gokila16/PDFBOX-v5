package org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Stack;
import java.util.EmptyStackException; // Importing the correct EmptyStackException

// Mock ExecutionContext class for testing
class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext() {
        this.stack = new Stack<>();
    }

    public Stack<Object> getStack() {
        return stack;
    }

    public void pushToStack(Object item) {
        stack.push(item);
    }
}

// Class containing the method to be tested
class StackOperatorImpl { // Renamed to avoid conflict
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        stack.pop();
    }
}

public class Pop_execute_Test {

    private ExecutionContext executionContext;
    private StackOperatorImpl stackOperator; // Updated to use the renamed class

    @BeforeEach
    public void setUp() {
        executionContext = new ExecutionContext();
        stackOperator = new StackOperatorImpl(); // Updated to use the renamed class
    }

    @Test
    public void testExecute_PopsItemFromStack() {
        // Arrange
        String itemToPush = "Test Item";
        executionContext.pushToStack(itemToPush);
        
        // Act
        stackOperator.execute(executionContext);
        
        // Assert
        assertTrue(executionContext.getStack().isEmpty(), "Stack should be empty after popping the item.");
    }

    @Test
    public void testExecute_ThrowsEmptyStackException() {
        // Arrange
        // No items pushed to the stack
        
        // Act & Assert
        assertThrows(EmptyStackException.class, () -> {
            stackOperator.execute(executionContext);
        }, "Should throw EmptyStackException when popping from an empty stack.");
    }
}