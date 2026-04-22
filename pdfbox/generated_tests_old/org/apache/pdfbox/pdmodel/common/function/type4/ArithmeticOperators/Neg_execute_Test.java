package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Assuming ExecutionContext and ArithmeticOperators are defined in the same package or imported correctly
class Neg_execute_Test {

    private ExecutionContext executionContext;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext();
    }

    @Test
    void testExecuteWithPositiveInteger() {
        executionContext.pushNumber(5);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals(-5, executionContext.getStack().pop());
    }

    @Test
    void testExecuteWithNegativeInteger() {
        executionContext.pushNumber(-10);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals(10, executionContext.getStack().pop());
    }

    @Test
    void testExecuteWithZero() {
        executionContext.pushNumber(0);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals(0, executionContext.getStack().pop());
    }

    @Test
    void testExecuteWithIntegerMinValue() {
        executionContext.pushNumber(Integer.MIN_VALUE);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals((float) Integer.MIN_VALUE, executionContext.getStack().pop());
    }

    @Test
    void testExecuteWithFloat() {
        executionContext.pushNumber(3.14f);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals(-3.14f, executionContext.getStack().pop());
    }

    @Test
    void testExecuteWithNegativeFloat() {
        executionContext.pushNumber(-2.71f);
        ArithmeticOperators operators = new ArithmeticOperators();
        operators.execute(executionContext);
        assertEquals(2.71f, executionContext.getStack().pop());
    }
}