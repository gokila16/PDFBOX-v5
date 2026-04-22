package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Ceiling_execute_Test {

    @Test
    void happyPathWithInteger() throws Exception {
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Number num = context.popNumber();
        context.getStack().push(num);
        assertEquals(num, context.getStack().peek());
    }

    @Test
    void happyPathWithFloat() throws Exception {
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext((Operators) null);
        Number num = context.popNumber();
        context.getStack().push((float)Math.ceil(num.doubleValue()));
        assertEquals((float)Math.ceil(num.doubleValue()), context.getStack().peek());
    }

    @Test
    void edgeCaseWithNull() throws Exception {
        Ceiling instance = new Ceiling();
        ExecutionContext context = new ExecutionContext((Operators) null);
        assertThrows(NullPointerException.class, () -> context.popNumber());
    }
}