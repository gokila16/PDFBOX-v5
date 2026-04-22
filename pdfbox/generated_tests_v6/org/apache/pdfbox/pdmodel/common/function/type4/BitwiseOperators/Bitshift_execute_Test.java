package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Bitshift_execute_Test {

    @Test
    void testExecuteWithPositiveShift() throws Exception {
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push(2); // int1
        stack.push(1); // shift
        context.setStack(stack); // Assuming a method to set the stack exists
        instance.execute(context);
        Assertions.assertEquals(4, stack.pop()); // 2 << 1 should equal 4
    }

    @Test
    void testExecuteWithNegativeShift() throws Exception {
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = new Stack<>();
        stack.push(4); // int1
        stack.push(-1); // shift
        context.setStack(stack); // Assuming a method to set the stack exists
        instance.execute(context);
        Assertions.assertEquals(2, stack.pop()); // 4 >> 1 should equal 2
    }

    @Test
    void testExecuteWithNullStack() throws Exception {
        Bitshift instance = new Bitshift();
        ExecutionContext context = new ExecutionContext((Operators) null);
        // TODO: Set stack to null
        context.setStack(null); // Set stack to null
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}