package org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Stack; // From SOURCE FILE IMPORTS

// The previous test failed because it was testing methods (checkNumber, max) from a different
// 'IfElse' class (com.example.IfElse) than the one intended for 'IfElse_execute_Test',
// which should test the 'execute(ExecutionContext context)' method.
// The 'No tests matching pattern "IfElse_execute_Test" were executed!' error indicates
// that Surefire either couldn't load the test class correctly due to dependency issues
// related to the wrong 'IfElse' class, or that the tests were deemed irrelevant for the
// intended target.
//
// To fix this, the import for 'com.example.IfElse' is removed (assuming the target IfElse
// class is in the same package or implicitly available), and the test methods are
// completely rewritten to test the 'execute' method.
//
// Since mocking frameworks are not allowed and new top-level classes cannot be introduced,
// anonymous inner classes are used for 'InstructionSequence' to allow verification of
// their 'execute' method calls. This is a standard Java testing pattern for interfaces
// or abstract classes when external mocking libraries are forbidden.

public class IfElse_execute_Test {

    @Test
    void testExecuteConditionTrue() throws Exception {
        IfElse ifElse = new IfElse();
        // Construct ExecutionContext as per "HOW TO CONSTRUCT EACH INPUT"
        ExecutionContext context = new ExecutionContext(null);

        // Use anonymous inner classes to create verifiable InstructionSequence instances.
        // This allows tracking if their 'execute' method was called.
        final boolean[] proc1Executed = {false}; // Use array for mutable boolean in anonymous class
        InstructionSequence proc1 = new InstructionSequence() {
            @Override
            public void execute(ExecutionContext ctx) {
                proc1Executed[0] = true;
                // Add an observable side effect to the stack for assertion
                ctx.getStack().push("PROC1_EXECUTED");
            }
        };

        final boolean[] proc2Executed = {false};
        InstructionSequence proc2 = new InstructionSequence() {
            @Override
            public void execute(ExecutionContext ctx) {
                proc2Executed[0] = true;
                ctx.getStack().push("PROC2_EXECUTED");
            }
        };

        // Push items onto the stack in the order expected by IfElse.execute:
        // proc2, then proc1, then the condition.
        context.getStack().push(Boolean.TRUE); // Condition
        context.getStack().push(proc1);        // proc1
        context.getStack().push(proc2);        // proc2

        // Execute the method under test
        ifElse.execute(context);

        // Assertions
        assertTrue(proc1Executed[0], "proc1 should have been executed when condition is true");
        assertFalse(proc2Executed[0], "proc2 should not have been executed when condition is true");
        assertEquals("PROC1_EXECUTED", context.getStack().pop(), "Stack should contain marker from proc1");
        assertTrue(context.getStack().isEmpty(), "Stack should be empty after execution and assertion");
    }

    @Test
    void testExecuteConditionFalse() throws Exception {
        IfElse ifElse = new IfElse();
        ExecutionContext context = new ExecutionContext(null);

        final boolean[] proc1Executed = {false};
        InstructionSequence proc1 = new InstructionSequence() {
            @Override
            public void execute(ExecutionContext ctx) {
                proc1Executed[0] = true;
                ctx.getStack().push("PROC1_EXECUTED");
            }
        };

        final boolean[] proc2Executed = {false};
        InstructionSequence proc2 = new InstructionSequence() {
            @Override
            public void execute(ExecutionContext ctx) {
                proc2Executed[0] = true;
                ctx.getStack().push("PROC2_EXECUTED");
            }
        };

        // Push items onto the stack in the order expected by IfElse.execute:
        // proc2, then proc1, then the condition.
        context.getStack().push(Boolean.FALSE); // Condition
        context.getStack().push(proc1);         // proc1
        context.getStack().push(proc2);         // proc2

        // Execute the method under test
        ifElse.execute(context);

        // Assertions
        assertFalse(proc1Executed[0], "proc1 should not have been executed when condition is false");
        assertTrue(proc2Executed[0], "proc2 should have been executed when condition is false");
        assertEquals("PROC2_EXECUTED", context.getStack().pop(), "Stack should contain marker from proc2");
        assertTrue(context.getStack().isEmpty(), "Stack should be empty after execution and assertion");
    }
}