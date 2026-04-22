package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;

// The previous test failed because it redefined production classes (Atan and ExecutionContext)
// as inner static classes within the test file. This violates the constraint
// "Do NOT recreate or redefine any production class." and prevents the test from
// running against the actual production code.
//
// The error "No tests matching pattern "Atan_execute_Test" were executed!"
// indicates that Maven Surefire could not properly discover or execute the tests,
// likely due to this fundamental misconfiguration where the test was not targeting
// the actual production classes.
//
// By removing the dummy classes, we assume that the actual production classes
// 'Atan' and 'ExecutionContext' are available in the same package
// (org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators)
// or are otherwise implicitly accessible without requiring new imports,
// thus adhering to the import constraints and allowing the test to run against
// the real implementation.

public class Atan_execute_Test {

    @Test
    public void testExecuteAtanQuadrantIV() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Float> stack = context.getStack();
        Float num = -1.0f;
        Float den = 0.0f;
        stack.push(num);
        stack.push(den);
        instance.execute(context);
        Assertions.assertEquals(270.0f, stack.pop(), 0.0001f);
    }

    @Test
    public void testExecuteAtanQuadrantI() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Float> stack = context.getStack();
        Float num = 1.0f;
        Float den = 0.0f;
        stack.push(num);
        stack.push(den);
        instance.execute(context);
        Assertions.assertEquals(90.0f, stack.pop(), 0.0001f);
    }

    @Test
    public void testExecuteAtanZeroDegrees() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Float> stack = context.getStack();
        Float num = 0.0f;
        Float den = 1.0f;
        stack.push(num);
        stack.push(den);
        instance.execute(context);
        Assertions.assertEquals(0.0f, stack.pop(), 0.0001f);
    }

    @Test
    public void testExecuteAtan180Degrees() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Float> stack = context.getStack();
        Float num = 0.0f;
        Float den = -1.0f;
        stack.push(num);
        stack.push(den);
        instance.execute(context);
        Assertions.assertEquals(180.0f, stack.pop(), 0.0001f);
    }

    @Test
    public void testExecuteAtanMinus180DegreesNormalized() throws Exception {
        Atan instance = new Atan();
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        Stack<Float> stack = context.getStack();
        Float num = -0.0f; // Represents negative zero for atan2 behavior
        Float den = -1.0f;
        stack.push(num);
        stack.push(den);
        instance.execute(context);
        Assertions.assertEquals(180.0f, stack.pop(), 0.0001f);
    }
}