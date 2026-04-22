package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators;
import org.apache.pdfbox.pdmodel.common.function.type4.Log; // This import is correct
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Log_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(100.0);
        Log instance = new Log();
        instance.execute(context);
        assertEquals(2.0f, context.getStack().pop());
    }

    @Test
    void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(1.0);
        Log instance = new Log();
        instance.execute(context);
        assertEquals(0.0f, context.getStack().pop());
    }

    @Test
    void exceptionTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.pushNumber(-10.0);
        Log instance = new Log();
        assertThrows(IllegalArgumentException.class, () -> instance.execute(context));
    }
}