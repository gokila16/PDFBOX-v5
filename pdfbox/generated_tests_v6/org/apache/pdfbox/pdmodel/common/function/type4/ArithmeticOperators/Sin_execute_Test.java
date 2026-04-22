package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Sin; // Added import for Sin
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.ExecutionContext; // Added import for ExecutionContext
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Operators; // Added import for Operators

class Sin_execute_Test {

    @Test
    void executeWithValidAngle() throws Exception {
        Sin instance = new Sin();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(30.0f); // Push a valid angle (30 degrees)
        instance.execute(context);
        Assertions.assertEquals(0.5f, context.getStack().popReal(), 0.001f); // Check if the sine of 30 degrees is 0.5
    }

    @Test
    void executeWithZeroAngle() throws Exception {
        Sin instance = new Sin();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(0.0f); // Push an angle of 0 degrees
        instance.execute(context);
        Assertions.assertEquals(0.0f, context.getStack().popReal(), 0.001f); // Check if the sine of 0 degrees is 0.0
    }

    @Test
    void executeWithNegativeAngle() throws Exception {
        Sin instance = new Sin();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(-90.0f); // Push an angle of -90 degrees
        instance.execute(context);
        Assertions.assertEquals(-1.0f, context.getStack().popReal(), 0.001f); // Check if the sine of -90 degrees is -1.0
    }

    @Test
    void executeWithEmptyStack() throws Exception {
        Sin instance = new Sin();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context)); // Expecting NullPointerException due to empty stack
    }
}