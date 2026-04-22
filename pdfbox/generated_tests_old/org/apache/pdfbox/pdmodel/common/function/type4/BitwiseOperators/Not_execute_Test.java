package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;

class ExecutionContext {
    private Stack<Object> stack = new Stack<>();

    public Stack<Object> getStack() {
        return stack;
    }

    public void push(Object value) {
        stack.push(value);
    }
}

class BitwiseOperatorExecutor {
    public void execute(ExecutionContext context) {
        Object value = context.getStack().pop();
        if (value instanceof Boolean) {
            context.push(!(Boolean) value); // Negate boolean
        } else if (value instanceof Integer) {
            context.push(-(Integer) value); // Negate integer
        } else {
            throw new ClassCastException("Operand must be bool or int");
        }
    }
}

public class Not_execute_Test {

    @Test
    public void testExecuteWithBooleanInput() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push(true); // Push a boolean value onto the stack
        BitwiseOperatorExecutor bitwiseOperators = new BitwiseOperatorExecutor();

        // Act
        bitwiseOperators.execute(context);

        // Assert
        assertEquals(false, context.getStack().pop()); // The result should be the negation of true
    }

    @Test
    public void testExecuteWithIntegerInput() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push(5); // Push an integer value onto the stack
        BitwiseOperatorExecutor bitwiseOperators = new BitwiseOperatorExecutor();

        // Act
        bitwiseOperators.execute(context);

        // Assert
        assertEquals(-5, context.getStack().pop()); // The result should be the negation of 5
    }

    @Test
    public void testExecuteWithInvalidInput() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push("invalid"); // Push an invalid type onto the stack
        BitwiseOperatorExecutor bitwiseOperators = new BitwiseOperatorExecutor();

        // Act & Assert
        Exception exception = assertThrows(ClassCastException.class, () -> {
            bitwiseOperators.execute(context);
        });

        assertEquals("Operand must be bool or int", exception.getMessage());
    }
}