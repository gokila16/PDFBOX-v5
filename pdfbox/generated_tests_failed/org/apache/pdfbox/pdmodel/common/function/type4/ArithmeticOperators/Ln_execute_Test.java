package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import java.util.EmptyStackException;

// Corrected imports based on error analysis:
// - 'package org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic does not exist'
//   suggests 'operators.arithmetic' is incorrect. Changed to 'operators'.
// - 'cannot find symbol class OperatorProcessor location: package org.apache.pdfbox.pdmodel.common.function.type4'
//   suggests OperatorProcessor is not directly in 'type4'. Moved to 'operators' package for consistency.
// - Assuming ExecutionContext is also in the 'operators' package for consistency with OperatorProcessor.
import org.apache.pdfbox.pdmodel.common.function.type4.operators.Ln;
import org.apache.pdfbox.pdmodel.common.function.type4.operators.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.operators.OperatorProcessor;

public class Ln_execute_Test {

    @Test
    public void execute_EmptyStack_ThrowsEmptyStackException() throws Exception {
        Ln instance = new Ln();
        // Cast null to OperatorProcessor as per ExecutionContext constructor signature
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        Assertions.assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }

    @Test
    public void execute_PositiveNumber_PushesCorrectLogarithm() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        // The stack returned by context.getStack() is likely Stack<Object>.
        Stack<Object> stack = context.getStack();
        stack.push(Math.E);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertEquals(1.0f, result.floatValue(), 0.0001f);
    }

    @Test
    public void execute_One_PushesZero() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        Stack<Object> stack = context.getStack();
        stack.push(1.0);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertEquals(0.0f, result.floatValue(), 0.0001f);
    }

    @Test
    public void execute_Zero_PushesNegativeInfinity() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        Stack<Object> stack = context.getStack();
        stack.push(0.0);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertEquals(Float.NEGATIVE_INFINITY, result.floatValue());
    }

    @Test
    public void execute_NegativeNumber_PushesNaN() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        Stack<Object> stack = context.getStack();
        stack.push(-1.0);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertTrue(Float.isNaN(result.floatValue()));
    }

    @Test
    public void execute_PositiveInfinity_PushesPositiveInfinity() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        Stack<Object> stack = context.getStack();
        stack.push(Double.POSITIVE_INFINITY);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result.floatValue());
    }

    @Test
    public void execute_NaN_PushesNaN() throws Exception {
        Ln instance = new Ln();
        ExecutionContext context = new ExecutionContext((OperatorProcessor) null);
        // Fix: 'incompatible types: java.util.Stack<java.lang.Object> cannot be converted to java.util.Stack<java.lang.Number>'
        Stack<Object> stack = context.getStack();
        stack.push(Double.NaN);
        instance.execute(context);
        Object poppedObject = stack.pop(); // Pop as Object
        Number result = (Number) poppedObject; // Cast to Number
        Assertions.assertTrue(Float.isNaN(result.floatValue()));
    }
}