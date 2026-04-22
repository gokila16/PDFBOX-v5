package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.lang.ArithmeticException;

// The original import for Mod was causing "package does not exist" and "cannot find symbol" errors.
// Assuming Mod is located in the same package as the test class to resolve these compilation issues,
// as per the strict constraints and error messages.
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators; // Added for ExecutionContext constructor

public class Mod_execute_Test {

    @Test
    public void testExecute_positiveNumbers() throws Exception {
        // Scenario: Verifies the modulo operation with positive integers, resulting in a positive remainder.
        // Covers branches: Branch 1
        // Setup:
        // Assumption: ExecutionContext is a concrete class with a public default constructor
        // and a public method `Stack<Integer> getStack()` that returns a mutable `java.util.Stack`.
        // This assumption is necessary to prepare the context for testing, as no construction
        // for ExecutionContext was provided in the problem description.
        Mod mod = new Mod();
        Operators operators = new Operators(); // Instantiate Operators as required by ExecutionContext constructor
        ExecutionContext context = new ExecutionContext(operators); // Pass Operators to constructor
        Stack<Object> stack = context.getStack(); // Changed to Stack<Object> to match actual return type
        stack.push(10); // This will be int1 after two pops
        stack.push(3);  // This will be int2 after the first pop
        // Method calls:
        mod.execute(context);
        // Assertions:
        Integer result = (Integer) stack.pop(); // Added explicit cast for safety
        Assertions.assertEquals(1, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecute_negativeDividend() throws Exception {
        // Scenario: Verifies the modulo operation with a negative dividend and positive divisor.
        // Covers branches: Branch 1
        // Setup:
        // Assumption: ExecutionContext as described in testExecute_positiveNumbers.
        Mod mod = new Mod();
        Operators operators = new Operators(); // Instantiate Operators as required by ExecutionContext constructor
        ExecutionContext context = new ExecutionContext(operators); // Pass Operators to constructor
        Stack<Object> stack = context.getStack(); // Changed to Stack<Object> to match actual return type
        stack.push(-10); // This will be int1
        stack.push(3);    // This will be int2
        // Method calls:
        mod.execute(context);
        // Assertions:
        Integer result = (Integer) stack.pop(); // Added explicit cast for safety
        Assertions.assertEquals(-1, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecute_negativeDivisor() throws Exception {
        // Scenario: Verifies the modulo operation with a positive dividend and negative divisor.
        // Covers branches: Branch 1
        // Setup:
        // Assumption: ExecutionContext as described in testExecute_positiveNumbers.
        Mod mod = new Mod();
        Operators operators = new Operators(); // Instantiate Operators as required by ExecutionContext constructor
        ExecutionContext context = new ExecutionContext(operators); // Pass Operators to constructor
        Stack<Object> stack = context.getStack(); // Changed to Stack<Object> to match actual return type
        stack.push(10);  // This will be int1
        stack.push(-3);  // This will be int2
        // Method calls:
        mod.execute(context);
        // Assertions:
        Integer result = (Integer) stack.pop(); // Added explicit cast for safety
        Assertions.assertEquals(1, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecute_zeroRemainder() throws Exception {
        // Scenario: Verifies the modulo operation when the remainder is zero.
        // Covers branches: Branch 1
        // Setup:
        // Assumption: ExecutionContext as described in testExecute_positiveNumbers.
        Mod mod = new Mod();
        Operators operators = new Operators(); // Instantiate Operators as required by ExecutionContext constructor
        ExecutionContext context = new ExecutionContext(operators); // Pass Operators to constructor
        Stack<Object> stack = context.getStack(); // Changed to Stack<Object> to match actual return type
        stack.push(10); // This will be int1
        stack.push(5);  // This will be int2
        // Method calls:
        mod.execute(context);
        // Assertions:
        Integer result = (Integer) stack.pop(); // Added explicit cast for safety
        Assertions.assertEquals(0, result);
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void testExecute_divisorIsZero_throwsArithmeticException() {
        // Scenario: Verifies that an `ArithmeticException` is thrown when the divisor (int2) is zero.
        // Covers branches: Branch 2
        // Setup:
        // Assumption: ExecutionContext as described in testExecute_positiveNumbers.
        Mod mod = new Mod();
        Operators operators = new Operators(); // Instantiate Operators as required by ExecutionContext constructor
        ExecutionContext context = new ExecutionContext(operators); // Pass Operators to constructor
        Stack<Object> stack = context.getStack(); // Changed to Stack<Object> to match actual return type
        stack.push(10); // This will be int1
        stack.push(0);  // This will be int2
        // Method calls:
        Assertions.assertThrows(ArithmeticException.class, () -> mod.execute(context));
        // Assertions:
        // Exception is asserted by assertThrows.
        // The method under test pops both operands before the division, so the stack should be empty.
        Assertions.assertTrue(stack.isEmpty());
    }
}