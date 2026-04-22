package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators.Cos; // Corrected import path for Cos
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;

class Cos_execute_Test {

    @Test
    void executeWithNullContext() throws Exception {
        // Scenario: Verifies that calling execute with a null ExecutionContext throws a NullPointerException.
        // Covers branches: Branch 1
        // Setup:
        Cos instance = new Cos();
        // Method calls:
        // instance.execute((ExecutionContext) null);
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }

    @Test
    void executeWithZeroAngle() throws Exception {
        // Scenario: Verifies the correct cosine calculation for an angle of 0 degrees.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected generic type to Stack<Object>
        stack.push(0.0f);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(1.0f, (Float) stack.pop(), 0.0001f); // Cast stack.pop() to Float
    }

    @Test
    void executeWithNinetyDegreeAngle() throws Exception {
        // Scenario: Verifies the correct cosine calculation for an angle of 90 degrees.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected generic type to Stack<Object>
        stack.push(90.0f);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(0.0f, (Float) stack.pop(), 0.0001f); // Cast stack.pop() to Float
    }

    @Test
    void executeWithOneEightyDegreeAngle() throws Exception {
        // Scenario: Verifies the correct cosine calculation for an angle of 180 degrees.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected generic type to Stack<Object>
        stack.push(180.0f);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(-1.0f, (Float) stack.pop(), 0.0001f); // Cast stack.pop() to Float
    }

    @Test
    void executeWithNegativeNinetyDegreeAngle() throws Exception {
        // Scenario: Verifies the correct cosine calculation for a negative angle of -90 degrees.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected generic type to Stack<Object>
        stack.push(-90.0f);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals(0.0f, (Float) stack.pop(), 0.0001f); // Cast stack.pop() to Float
    }

    @Test
    void executeWithFortyFiveDegreeAngle() throws Exception {
        // Scenario: Verifies the correct cosine calculation for an angle of 45 degrees.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        Cos instance = new Cos();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack(); // Corrected generic type to Stack<Object>
        stack.push(45.0f);
        // Method calls:
        instance.execute(context);
        // Assertions:
        Assertions.assertEquals((float)Math.cos(Math.toRadians(45.0f)), (Float) stack.pop(), 0.0001f); // Cast stack.pop() to Float
    }
}