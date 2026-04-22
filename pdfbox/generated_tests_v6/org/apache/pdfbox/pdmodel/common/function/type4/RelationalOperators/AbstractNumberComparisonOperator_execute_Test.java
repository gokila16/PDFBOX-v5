package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.AbstractNumberComparisonOperator;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operators;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AbstractNumberComparisonOperator_execute_Test {

    private AbstractNumberComparisonOperator receiver;

    @BeforeEach
    public void setUp() {
        receiver = new AbstractNumberComparisonOperator() {
            @Override
            protected boolean compare(Number num1, Number num2) {
                return num1.doubleValue() == num2.doubleValue(); // Example implementation
            }
        };
    }

    @Test
    public void happyPathTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push(5);
        stack.push(10);
        receiver.execute(context);
        Assertions.assertEquals(true, stack.pop());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Stack<Object> stack = context.getStack();
        stack.push(10);
        stack.push(10);
        receiver.execute(context);
        Assertions.assertEquals(true, stack.pop());
    }

    @Test
    public void nullInputTest() throws Exception {
        ExecutionContext context = new ExecutionContext((Operators) null);
        Assertions.assertThrows(NullPointerException.class, () -> receiver.execute(context));
    }
}