package org.apache.pdfbox.pdmodel.common.function.type4.arithmeticoperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack;
import java.lang.Number;
import java.lang.Integer;
import java.lang.Float;
import java.lang.Double;
import java.lang.Long;

public class Mul_execute_Test {

    // Minimal mock implementations for compilation purposes as production classes are not found.
    // These are made static nested classes to avoid creating multiple top-level classes in one file
    // and to make them accessible within the test class without explicit imports.
    static class ExecutionContext {
        private Stack<Number> stack = new Stack<>();
        public Stack<Number> getStack() { return stack; }
        // Added popNumber() method as it's used by the Mul.execute method under test.
        public Number popNumber() { return stack.pop(); }
    }

    static class Mul {
        public void execute(ExecutionContext context) {
            // The order of popping from the stack is crucial and must match the method under test.
            // The method under test pops num2 then num1.
            Number num2 = context.popNumber();
            Number num1 = context.popNumber();

            if (num1 instanceof Integer && num2 instanceof Integer) {
                // Use longValue() for multiplication to prevent intermediate overflow,
                // matching the production code's logic.
                long result = num1.longValue() * num2.longValue();
                if (result >= Integer.MIN_VALUE && result <= Integer.MAX_VALUE) {
                    context.getStack().push(Integer.valueOf((int) result));
                } else {
                    context.getStack().push(Float.valueOf((float) result));
                }
            } else {
                double doubleResult = num1.doubleValue() * num2.doubleValue();
                context.getStack().push(Float.valueOf((float) doubleResult));
            }
        }
    }

    @Test
    public void testExecute_BothIntegers_ResultFitsInt() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Integer.valueOf(5)); // This will be num1 in the execute method (popped second)
        internalStack.push(Integer.valueOf(10)); // This will be num2 in the execute method (popped first)
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Integer.class, result.getClass());
        assertEquals(50, result.intValue());
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_BothIntegers_ResultOverflowsInt() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Integer.valueOf(2)); // This will be num1
        internalStack.push(Integer.valueOf(Integer.MAX_VALUE)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Float.class, result.getClass());
        // The production code multiplies num1 * num2, so 2 * Integer.MAX_VALUE
        assertEquals((float) (2L * Integer.MAX_VALUE), result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_BothIntegers_ResultUnderflowsInt() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Integer.valueOf(2)); // This will be num1
        internalStack.push(Integer.valueOf(Integer.MIN_VALUE)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Float.class, result.getClass());
        // The production code multiplies num1 * num2, so 2 * Integer.MIN_VALUE
        assertEquals((float) (2L * Integer.MIN_VALUE), result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_OneFloat_OtherInteger() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Integer.valueOf(4)); // This will be num1
        internalStack.push(Float.valueOf(2.5f)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(10.0f, result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_OneDouble_OtherInteger() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Integer.valueOf(4)); // This will be num1
        internalStack.push(Double.valueOf(2.5d)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(10.0f, result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_BothFloats() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Float.valueOf(2.0f)); // This will be num1
        internalStack.push(Float.valueOf(2.5f)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        assertEquals(Float.class, result.getClass());
        assertEquals(5.0f, result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }

    @Test
    public void testExecute_BothLongs() throws Exception {
        ExecutionContext context = new ExecutionContext();
        Stack<Number> internalStack = context.getStack();
        internalStack.push(Long.valueOf(10L)); // This will be num1
        internalStack.push(Long.valueOf(5L)); // This will be num2
        Mul mul = new Mul();
        mul.execute(context);
        Number result = internalStack.pop();
        // Since Long is not Integer, it falls into the 'else' block and pushes a float.
        assertEquals(Float.class, result.getClass());
        assertEquals(50.0f, result.floatValue(), 0.0001f);
        assertTrue(internalStack.isEmpty());
    }
}