package org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;

import java.util.Stack;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Mul_execute_Test {

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext();
        context.getStack().push(3); // Push first integer
        context.getStack().push(4); // Push second integer
        execute(context);
        assertEquals(12, context.getStack().pop());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext();
        context.getStack().push(Integer.MAX_VALUE); // Push first integer
        context.getStack().push(2); // Push second integer
        execute(context);
        assertEquals((float) (Integer.MAX_VALUE * 2L), context.getStack().pop());
    }

    @Test
    public void nullInputTest() throws Exception {
        assertThrows(NullPointerException.class, () -> execute((ExecutionContext) null));
    }

    public void execute(ExecutionContext context) {
        Number num2 = context.popNumber();
        Number num1 = context.popNumber();
        if (num1 instanceof Integer && num2 instanceof Integer) {
            long result = num1.longValue() * num2.longValue();
            if (result >= Integer.MIN_VALUE && result <= Integer.MAX_VALUE) {
                context.getStack().push((int)result);
            } else {
                context.getStack().push((float)result);
            }
        } else {
            double result = num1.doubleValue() * num2.doubleValue();
            context.getStack().push((float)result);
        }
    }
}