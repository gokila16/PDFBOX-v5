package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assuming ExecutionContext and ArithmeticOperators are defined in the same package
class Exp_execute_Test {

    private ExecutionContext executionContext;
    private ArithmeticOperators arithmeticOperators;

    @BeforeEach
    void setUp() {
        executionContext = new ExecutionContext();
        arithmeticOperators = new ArithmeticOperators();
    }

    @Test
    void testExecute_WithSimpleValues() {
        // Arrange
        executionContext.pushNumber(1); // exponent
        executionContext.pushNumber(2); // base

        // Act
        arithmeticOperators.execute(executionContext);

        // Assert
        // Assuming the execute method pushes the result of 2^1 onto the context
        float expectedValue = (float) Math.pow(2, 1); // 2^1 = 2
        float actualValue = executionContext.popNumber().floatValue();
        assertEquals(expectedValue, actualValue, "The result of 2^1 should be 2");
    }
}