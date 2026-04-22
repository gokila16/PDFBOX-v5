package org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class False_execute_Test {

    @Test
    void happyPathExecute() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        False instance = new False();
        instance.execute(context);
        Assertions.assertEquals(Boolean.FALSE, context.getStack().peek());
    }

    @Test
    void edgeCaseExecute() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        False instance = new False();
        instance.execute(context);
        Assertions.assertFalse(context.getStack().isEmpty());
    }

    @Test
    void nullContextExecute() throws Exception {
        False instance = new False();
        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(null));
    }
}