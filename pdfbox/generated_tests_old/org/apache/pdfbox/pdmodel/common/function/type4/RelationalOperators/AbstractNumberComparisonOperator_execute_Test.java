package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext() {
        this.stack = new Stack<>();
    }

    public Stack<Object> getStack() {
        return stack;
    }
}

abstract class AbstractNumberComparisonOperator {
    public abstract void execute(ExecutionContext context);

    protected boolean compare(Number num1, Number num2) {
        return num1.doubleValue() < num2.doubleValue();
    }
}

class LessThanOperator extends AbstractNumberComparisonOperator {
    @Override
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        Object op2 = stack.pop();
        Object op1 = stack.pop();
        Number num1 = (Number) op1;
        Number num2 = (Number) op2;
        boolean result = compare(num1, num2);
        stack.push(result);
    }
}

public class AbstractNumberComparisonOperator_execute_Test {

    private ExecutionContext executionContext;
    private LessThanOperator lessThanOperator;

    @BeforeEach
    public void setUp() {
        executionContext = new ExecutionContext();
        lessThanOperator = new LessThanOperator();
    }

    @Test
    public void testExecute_WithLessThanComparison_ShouldPushTrue() {
        // Arrange
        executionContext.getStack().push(5);
        executionContext.getStack().push(10);

        // Act
        lessThanOperator.execute(executionContext);

        // Assert
        boolean result = (Boolean) executionContext.getStack().pop();
        assertEquals(true, result, "Expected 5 to be less than 10");
    }

    @Test
    public void testExecute_WithGreaterThanComparison_ShouldPushFalse() {
        // Arrange
        executionContext.getStack().push(15);
        executionContext.getStack().push(10);

        // Act
        lessThanOperator.execute(executionContext);

        // Assert
        boolean result = (Boolean) executionContext.getStack().pop();
        assertEquals(false, result, "Expected 15 to not be less than 10");
    }

    @Test
    public void testExecute_WithEqualValues_ShouldPushFalse() {
        // Arrange
        executionContext.getStack().push(10);
        executionContext.getStack().push(10);

        // Act
        lessThanOperator.execute(executionContext);

        // Assert
        boolean result = (Boolean) executionContext.getStack().pop();
        assertEquals(false, result, "Expected 10 to not be less than 10");
    }
}