package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Mock implementation of ExecutionContext
class ExecutionContext {
    private final java.util.Stack<Double> stack = new java.util.Stack<>();

    public void pushNumber(double number) {
        stack.push(number);
    }

    public double popNumber() {
        return stack.pop();
    }
}

// Mock implementation of Abs_execute
class Abs_execute {
    public void execute(ExecutionContext context) {
        double number = context.popNumber();
        context.pushNumber(Math.abs(number));
    }
}

// Renamed test class to avoid conflict
class AbsExecuteTest {

    private ExecutionContext executionContext;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext();
    }

    @Test
    void testExecuteWithPositiveInteger() {
        executionContext.pushNumber(5);
        new Abs_execute().execute(executionContext);
        assertEquals(5, executionContext.popNumber());
    }

    @Test
    void testExecuteWithNegativeInteger() {
        executionContext.pushNumber(-10);
        new Abs_execute().execute(executionContext);
        assertEquals(10, executionContext.popNumber());
    }

    @Test
    void testExecuteWithPositiveFloat() {
        executionContext.pushNumber(3.14);
        new Abs_execute().execute(executionContext);
        assertEquals(3.14, executionContext.popNumber());
    }

    @Test
    void testExecuteWithNegativeFloat() {
        executionContext.pushNumber(-2.71);
        new Abs_execute().execute(executionContext);
        assertEquals(2.71, executionContext.popNumber());
    }

    @Test
    void testExecuteWithZero() {
        executionContext.pushNumber(0);
        new Abs_execute().execute(executionContext);
        assertEquals(0, executionContext.popNumber());
    }
}