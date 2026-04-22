package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext() {
        this.stack = new Stack<>();
    }

    public Stack<Object> getStack() {
        return stack;
    }

    public void push(Object value) {
        stack.push(value);
    }
}

class Eq {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        Object op2 = stack.pop();
        Object op1 = stack.pop();
        boolean result = isEqual(op1, op2);
        stack.push(result);
    }

    private boolean isEqual(Object op1, Object op2) {
        return op1.equals(op2);
    }
}

public class EqTest { // Renamed class to avoid conflict

    @Test
    public void testExecute_WithEqualObjects_ShouldPushTrue() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push("test");
        context.push("test");
        Eq eqOperator = new Eq();

        // Act
        eqOperator.execute(context);

        // Assert
        assertEquals(true, context.getStack().pop());
    }

    @Test
    public void testExecute_WithDifferentObjects_ShouldPushFalse() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push("test1");
        context.push("test2");
        Eq eqOperator = new Eq();

        // Act
        eqOperator.execute(context);

        // Assert
        assertEquals(false, context.getStack().pop());
    }

    @Test
    public void testExecute_WithNullAndNonNull_ShouldPushFalse() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push(null);
        context.push("test");
        Eq eqOperator = new Eq();

        // Act
        eqOperator.execute(context);

        // Assert
        assertEquals(false, context.getStack().pop());
    }

    @Test
    public void testExecute_WithTwoNulls_ShouldPushTrue() {
        // Arrange
        ExecutionContext context = new ExecutionContext();
        context.push(null);
        context.push(null);
        Eq eqOperator = new Eq();

        // Act
        eqOperator.execute(context);

        // Assert
        assertEquals(true, context.getStack().pop());
    }
}