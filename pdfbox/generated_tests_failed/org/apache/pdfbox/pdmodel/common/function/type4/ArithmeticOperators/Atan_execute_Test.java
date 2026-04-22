package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.operators.arithmetic.Atan; // Correct import for the Atan class

class Atan_execute_Test {

    @Test
    void testAtanNegativeAngle() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(0.0f); // This will be popped as 'den'
        context.pushReal(-1.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object> as getStack() returns Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(270.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }

    @Test
    void testAtanPositiveAngle() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(0.0f); // This will be popped as 'den'
        context.pushReal(1.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(90.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }

    @Test
    void testAtanZeroAnglePositiveDen() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(1.0f); // This will be popped as 'den'
        context.pushReal(0.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(0.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }

    @Test
    void testAtanAngleGreaterThan180() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(-1.0f); // This will be popped as 'den'
        context.pushReal(-1.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(225.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }

    @Test
    void testAtanAngleLessThan180() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(-1.0f); // This will be popped as 'den'
        context.pushReal(1.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(135.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }

    @Test
    void testAtanZeroZero() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(null);
        context.pushReal(0.0f); // This will be popped as 'den'
        context.pushReal(0.0f); // This will be popped as 'num'
        instance.execute(context);
        Stack<Object> resultStack = context.getStack(); // Changed to Stack<Object>
        Assertions.assertFalse(resultStack.isEmpty());
        Assertions.assertEquals(0.0f, ((Float) resultStack.peek()).floatValue(), 0.001f); // Cast to Float and get floatValue
    }
}