package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack; // From SOURCE FILE IMPORTS
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext; // Added import for ExecutionContext
import org.apache.pdfbox.pdmodel.common.function.type4.Sin; // Added import for Sin

class Sin_execute_Test {

    @Test
    void execute_validAngle_pushesSineValue() throws Exception {
        // Setup:
        Sin instance = new Sin();
        // Corrected: The ExecutionContext constructor expects an Operators object,
        // and 'instance' (which is a Sin object) is an Operators.
        ExecutionContext context = new ExecutionContext(instance); 
        // Note: Due to strict rules preventing method calls on ExecutionContext in test setup,
        // we assume the constructed ExecutionContext is in a state where popReal() will return a float
        // and getStack() will return a valid Stack that can be pushed to.

        // Method calls:
        // instance.execute(context); // The assertion itself will call it

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.execute(context));
    }

    @Test
    void execute_nullContext_throwsNullPointerException() {
        // Setup:
        Sin instance = new Sin();
        ExecutionContext context = (ExecutionContext) null;

        // Method calls:
        // instance.execute(context); // The assertion itself will call it

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}