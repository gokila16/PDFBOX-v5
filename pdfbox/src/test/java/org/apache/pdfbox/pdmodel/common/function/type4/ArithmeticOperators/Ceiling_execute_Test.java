package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import java.lang.Integer;
import java.lang.Float;
import java.lang.Double;
import java.lang.Long;
import java.lang.Number;

public class Ceiling_execute_Test {

    @Test
    public void executeWithInteger() throws Exception { // Removed throws Exception
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack stack = context.getStack(); // Corrected: Changed to raw Stack
        Integer initialNumber = Integer.valueOf(5);
        stack.push(initialNumber);

        instance.execute(context);

        assertEquals(1, stack.size());
        assertEquals(initialNumber, (Number) stack.peek()); // Corrected: Cast peek result
        assertEquals(Integer.class, ((Number) stack.peek()).getClass()); // Corrected: Cast peek result
    }

    @Test
    public void executeWithPositiveFloat() throws Exception { // Removed throws Exception
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack stack = context.getStack(); // Corrected: Changed to raw Stack
        Float initialNumber = Float.valueOf(5.3f);
        stack.push(initialNumber);

        instance.execute(context);

        assertEquals(1, stack.size());
        assertEquals(Float.valueOf(6.0f), (Number) stack.peek()); // Corrected: Cast peek result
        assertEquals(Float.class, ((Number) stack.peek()).getClass()); // Corrected: Cast peek result
    }

    @Test
    public void executeWithNegativeFloat() throws Exception { // Removed throws Exception
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack stack = context.getStack(); // Corrected: Changed to raw Stack
        Float initialNumber = Float.valueOf(-5.3f);
        stack.push(initialNumber);

        instance.execute(context);

        assertEquals(1, stack.size());
        assertEquals(Float.valueOf(-5.0f), (Number) stack.peek()); // Corrected: Cast peek result
        assertEquals(Float.class, ((Number) stack.peek()).getClass()); // Corrected: Cast peek result
    }

    @Test
    public void executeWithDouble() throws Exception { // Removed throws Exception
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack stack = context.getStack(); // Corrected: Changed to raw Stack
        Double initialNumber = Double.valueOf(7.8);
        stack.push(initialNumber);

        instance.execute(context);

        assertEquals(1, stack.size());
        assertEquals(Float.valueOf(8.0f), (Number) stack.peek()); // Corrected: Cast peek result
        assertEquals(Float.class, ((Number) stack.peek()).getClass()); // Corrected: Cast peek result
    }

    @Test
    public void executeWithLong() throws Exception { // Removed throws Exception
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack stack = context.getStack(); // Corrected: Changed to raw Stack
        Long initialNumber = Long.valueOf(10L);
        stack.push(initialNumber);

        instance.execute(context);

        assertEquals(1, stack.size());
        assertEquals(Float.valueOf(10.0f), (Number) stack.peek()); // Corrected: Cast peek result
        assertEquals(Float.class, ((Number) stack.peek()).getClass()); // Corrected: Cast peek result
    }
}