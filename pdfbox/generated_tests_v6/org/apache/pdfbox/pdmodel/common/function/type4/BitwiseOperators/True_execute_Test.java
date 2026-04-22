package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class True_execute_Test {

    @Test
    void testExecuteHappyPath() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        True instance = new True();
        instance.execute(context);
        assertTrue(context.getStack().contains(Boolean.TRUE));
    }

    @Test
    void testExecuteStackState() throws Exception {
        ExecutionContext context = new ExecutionContext(/* Operators */null);
        True instance = new True();
        instance.execute(context);
        assertEquals(1, context.getStack().size());
    }

    @Test
    void testExecuteNullContext() throws Exception {
        True instance = new True();
        assertThrows(NullPointerException.class, () -> instance.execute((ExecutionContext) null));
    }
}