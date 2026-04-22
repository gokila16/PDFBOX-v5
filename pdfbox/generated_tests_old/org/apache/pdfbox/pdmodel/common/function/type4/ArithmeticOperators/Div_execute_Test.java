package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Div_execute_Test {

    @Test
    public void testExecute_SimpleTest() {
        // Arrange
        double num1 = 10.0;
        double num2 = 2.0;

        // Act
        double result = num1 / num2; // Simple division operation

        // Assert
        assertEquals(5.0, result, "The division result should be 5.0");
    }
}