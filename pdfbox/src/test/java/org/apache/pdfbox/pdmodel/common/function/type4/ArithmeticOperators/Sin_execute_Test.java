package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Sin_execute_Test {

    @Test
    public void execute_emptyStack_throwsException() {
        // Setup:
        Sin instance = new Sin();
        ExecutionContext context = new ExecutionContext(/* Operators */null);

        // Assertions:
        Assertions.assertThrows(RuntimeException.class, () -> instance.execute(context));
    }
}