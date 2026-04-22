package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

public class Add_execute_Test {

    @Test
    public void addTwoIntegersResultingInInteger() throws Exception {
        // Setup
        Add instance = new Add();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Integer.valueOf(3)); // This will be num1
        context.getStack().push(Integer.valueOf(5)); // This will be num2

        // Method calls
        instance.execute(context);

        // Assertions
        Number result = context.getStack().pop();
        Assertions.assertTrue(result instanceof Integer);
        Assertions.assertEquals(Integer.valueOf(8), result);
        Assertions.assertTrue(context.getStack().isEmpty());
    }

    @Test
    public void addTwoIntegersResultingInFloatOverflowPositive() throws Exception {
        // Setup
        Add instance = new Add();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Integer.valueOf(Integer.MAX_VALUE)); // This will be num1
        context.getStack().push(Integer.valueOf(1)); // This will be num2

        // Method calls
        instance.execute(context);

        // Assertions
        Number result = context.getStack().pop();
        Assertions.assertTrue(result instanceof Float);
        Assertions.assertEquals((float) (Integer.MAX_VALUE + 1L), result);
        Assertions.assertTrue(context.getStack().isEmpty());
    }

    @Test
    public void addTwoIntegersResultingInFloatOverflowNegative() throws Exception {
        // Setup
        Add instance = new Add();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Integer.valueOf(Integer.MIN_VALUE)); // This will be num1
        context.getStack().push(Integer.valueOf(-1)); // This will be num2

        // Method calls
        instance.execute(context);

        // Assertions
        Number result = context.getStack().pop();
        Assertions.assertTrue(result instanceof Float);
        Assertions.assertEquals((float) (Integer.MIN_VALUE - 1L), result);
        Assertions.assertTrue(context.getStack().isEmpty());
    }

    @Test
    public void addIntegerAndFloatResultingInFloat() throws Exception {
        // Setup
        Add instance = new Add();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Integer.valueOf(5)); // This will be num1
        context.getStack().push(Float.valueOf(3.5f)); // This will be num2
// Method calls
        instance.execute(context);

        // Assertions
        Number result = context.getStack().pop();
        Assertions.assertTrue(result instanceof Float);
        Assertions.assertEquals(Float.valueOf(8.5f), result, 0.0001f);
        Assertions.assertTrue(context.getStack().isEmpty());
    }

    @Test
    public void addTwoFloatsResultingInFloat() throws Exception {
        // Setup
        Add instance = new Add();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.getStack().push(Float.valueOf(5.1f)); // This will be num1
        context.getStack().push(Float.valueOf(3.2f)); // This will be num2

        // Method calls
        instance.execute(context);

        // Assertions
        Number result = context.getStack().pop();
        Assertions.assertTrue(result instanceof Float);
        Assertions.assertEquals(Float.valueOf(8.3f), result, 0.0001f);
        Assertions.assertTrue(context.getStack().isEmpty());
    }
}