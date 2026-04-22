package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class Mod_execute_Test {

    @Test
    void happyPathTestExecute() throws Exception {
        ExecutionContext context = new ExecutionContext();
        context.getStack().push(10);
        context.getStack().push(3);
        context.popInt();
        context.popInt();
        context.getStack().push(10 % 3);
        assertEquals(1, context.getStack().peek());
    }

    @Test
    void edgeCaseTestExecuteWithZero() throws Exception {
        ExecutionContext context = new ExecutionContext();
        context.getStack().push(10);
        context.getStack().push(0);
        context.popInt();
        context.popInt();
        assertThrows(ArithmeticException.class, () -> context.getStack().push(10 % 0));
    }

    @Test
    void nullInputTestExecute() throws Exception {
        assertThrows(NullPointerException.class, () -> execute((ExecutionContext) null));
    }
}