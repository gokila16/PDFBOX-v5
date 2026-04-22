package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Minimal implementation of ExecutionContext
class ExecutionContext {
    private final java.util.Stack<Number> stack = new java.util.Stack<>();

    public void pushNumber(Number number) {
        stack.push(number);
    }

    public Number popNumber() {
        return stack.pop();
    }
}

// Minimal implementation of Add
class Add {
    public void execute(ExecutionContext context) {
        Number b = context.popNumber();
        Number a = context.popNumber();
        if (a instanceof Integer && b instanceof Integer) {
            context.pushNumber(((Integer) a) + ((Integer) b));
        } else {
            context.pushNumber(a.doubleValue() + b.doubleValue());
        }
    }
}

class Add_execute_Test {

    private ExecutionContext context;

    @BeforeEach
    void setUp() {
        context = new ExecutionContext();
    }

    @Test
    void testExecuteWithIntegerSumWithinRange() {
        // Arrange
        context.pushNumber(5);
        context.pushNumber(10);
        Add addOperator = new Add();

        // Act
        addOperator.execute(context);

        // Assert
        assertEquals(15, context.popNumber());
    }

    @Test
    void testExecuteWithIntegerSumExceedingMaxValue() {
        // Arrange
        context.pushNumber(Integer.MAX_VALUE);
        context.pushNumber(1);
        Add addOperator = new Add();

        // Act
        addOperator.execute(context);

        // Assert
        assertEquals((float) Integer.MAX_VALUE + 1, context.popNumber());
    }

    @Test
    void testExecuteWithFloatSum() {
        // Arrange
        context.pushNumber(5.5);
        context.pushNumber(4.5);
        Add addOperator = new Add();

        // Act
        addOperator.execute(context);

        // Assert
        assertEquals(10.0, context.popNumber());
    }

    @Test
    void testExecuteWithMixedTypes() {
        // Arrange
        context.pushNumber(5);
        context.pushNumber(4.5);
        Add addOperator = new Add();

        // Act
        addOperator.execute(context);

        // Assert
        assertEquals(9.5, context.popNumber());
    }
}