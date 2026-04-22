package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.util.EmptyStackException;
// Removed redundant imports for java.lang.Number, java.lang.Math, java.lang.Float
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Log;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Added import for Operators class

public class Log_execute_Test {

    @Test
    void testLogOfPositiveNumber() throws Exception {
        Log instance = new Log();
        // Root cause: Passing bare null to ExecutionContext constructor violates constraint 7.
        // The constructor expects an 'Operators' object. Casting null to (Operators) null fixes this.
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(100);

        instance.execute(context);
        Stack<Number> stack = context.getStack();
        Number poppedNumber = stack.pop();
        float resultFloat = poppedNumber.floatValue();

        Assertions.assertEquals(2.0f, resultFloat, 0.0001f);
    }

    @Test
    void testLogOfZero() throws Exception {
        Log instance = new Log();
        // Root cause: Passing bare null to ExecutionContext constructor violates constraint 7.
        // The constructor expects an 'Operators' object. Casting null to (Operators) null fixes this.
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(0);

        instance.execute(context);
        Stack<Number> stack = context.getStack();
        Number poppedNumber = stack.pop();
        float resultFloat = poppedNumber.floatValue();

        Assertions.assertEquals(Float.NEGATIVE_INFINITY, resultFloat);
    }

    @Test
    void testLogOfNegativeNumber() throws Exception {
        Log instance = new Log();
        // Root cause: Passing bare null to ExecutionContext constructor violates constraint 7.
        // The constructor expects an 'Operators' object. Casting null to (Operators) null fixes this.
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push(-10);

        instance.execute(context);
        Stack<Number> stack = context.getStack();
        Number poppedNumber = stack.pop();
        float resultFloat = poppedNumber.floatValue();

        Assertions.assertTrue(Float.isNaN(resultFloat));
    }

    @Test
    void testExecuteThrowsWhenStackIsEmpty() throws Exception {
        Log instance = new Log();
        // Root cause: Passing bare null to ExecutionContext constructor violates constraint 7.
        // The constructor expects an 'Operators' object. Casting null to (Operators) null fixes this.
        ExecutionContext context = new ExecutionContext((Operators) null);
        // Stack is empty by default

        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}