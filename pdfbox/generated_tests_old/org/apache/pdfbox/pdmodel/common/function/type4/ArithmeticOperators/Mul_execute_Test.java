package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assuming ArithmeticOperators is a class that has a method execute(ExecutionContext context)
public class Mul_execute_Test {

    private ExecutionContext context;
    private ArithmeticOperators arithmeticOperators;

    @BeforeEach
    void setUp() {
        context = new ExecutionContext(); // Ensure this class exists in your project
        arithmeticOperators = new ArithmeticOperators(); // Ensure this class exists in your project
    }

    @Test
    void testExecute_withIntegerOperands() {
        // Arrange
        context.pushNumber(3);
        context.pushNumber(4);

        // Act
        arithmeticOperators.execute(context);

        // Assert
        assertEquals(12, context.popNumber());
    }

    @Test
    void testExecute_withLargeIntegerResult() {
        // Arrange
        context.pushNumber(Integer.MAX_VALUE);
        context.pushNumber(2);

        // Act
        arithmeticOperators.execute(context);

        // Assert
        assertEquals((float) (Integer.MAX_VALUE * 2L), context.popNumber());
    }

    @Test
    void testExecute_withDoubleOperands() {
        // Arrange
        context.pushNumber(2.5);
        context.pushNumber(4.0);

        // Act
        arithmeticOperators.execute(context);

        // Assert
        assertEquals(10.0f, context.popNumber());
    }

    @Test
    void testExecute_withMixedOperands() {
        // Arrange
        context.pushNumber(3.5);
        context.pushNumber(2);

        // Act
        arithmeticOperators.execute(context);

        // Assert
        assertEquals(7.0f, context.popNumber());
    }
}