package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Truncate_execute_Test {

    @Test
    void happyPathWithInteger() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5);
        Truncate.execute(context);
        assertEquals(5, context.getStack().pop());
    }

    @Test
    void happyPathWithFloat() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        context.pushNumber(5.9f);
        Truncate.execute(context);
        assertEquals(5, context.getStack().pop());
    }

    @Test
    void nullInputThrowsException() throws Exception {
        assertThrows(NullPointerException.class, () -> Truncate.execute((ExecutionContext) null));
    }
}