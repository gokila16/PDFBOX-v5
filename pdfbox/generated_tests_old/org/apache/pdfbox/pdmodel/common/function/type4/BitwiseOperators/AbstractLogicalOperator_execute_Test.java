package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ExecutionContext {
    private Stack<Object> stack;

    public ExecutionContext() {
        this.stack = new Stack<>();
    }

    public Stack<Object> getStack() {
        return stack;
    }
}

class AbstractLogicalOperator {
    public void execute(ExecutionContext context) {
        Stack<Object> stack = context.getStack();
        Object op2 = stack.pop();
        Object op1 = stack.pop();
        if (op1 instanceof Boolean && op2 instanceof Boolean) {
            boolean bool1 = (Boolean) op1;
            boolean bool2 = (Boolean) op2;
            boolean result = applyForBoolean(bool1, bool2);
            stack.push(result);
        } else if (op1 instanceof Integer && op2 instanceof Integer) {
            int int1 = (Integer) op1;
            int int2 = (Integer) op2;
            int result = applyforInteger(int1, int2);
            stack.push(result);
        } else {
            throw new ClassCastException("Operands must be bool/bool or int/int");
        }
    }

    protected boolean applyForBoolean(boolean bool1, boolean bool2) {
        return bool1 && bool2; // Example operation
    }

    protected int applyforInteger(int int1, int int2) {
        return int1 + int2; // Example operation
    }
}

public class AbstractLogicalOperator_execute_Test {

    private AbstractLogicalOperator logicalOperator;
    private ExecutionContext executionContext;

    @BeforeEach
    public void setUp() {
        logicalOperator = new AbstractLogicalOperator();
        executionContext = new ExecutionContext();
    }

    @Test
    public void testExecuteWithBooleanOperands() {
        executionContext.getStack().push(true);
        executionContext.getStack().push(false);

        logicalOperator.execute(executionContext);

        boolean result = (Boolean) executionContext.getStack().pop();
        assertFalse(result, "Expected result for AND operation with true and false should be false.");
    }

    @Test
    public void testExecuteWithIntegerOperands() {
        executionContext.getStack().push(5);
        executionContext.getStack().push(10);

        logicalOperator.execute(executionContext);

        int result = (Integer) executionContext.getStack().pop();
        assertEquals(15, result, "Expected result for addition of 5 and 10 should be 15.");
    }

    @Test
    public void testExecuteWithInvalidOperands() {
        executionContext.getStack().push("invalid");
        executionContext.getStack().push(10);

        Exception exception = assertThrows(ClassCastException.class, () -> {
            logicalOperator.execute(executionContext);
        });

        assertEquals("Operands must be bool/bool or int/int", exception.getMessage());
    }
}