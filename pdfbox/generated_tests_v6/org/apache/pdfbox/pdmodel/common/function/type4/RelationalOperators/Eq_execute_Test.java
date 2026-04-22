package org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;

import java.util.Stack;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Eq_execute_Test {

    @Test
    void happyPathTest() throws Exception {
        Stack<Object> stack = new Stack<>();
        stack.push("test");
        stack.push("test");
        ExecutionContext context = new ExecutionContext(stack);
        Eq instance = new Eq();
        instance.execute(context);
        assertEquals(true, stack.peek());
    }

    @Test
    void notEqualTest() throws Exception {
        Stack<Object> stack = new Stack<>();
        stack.push("test");
        stack.push("different");
        ExecutionContext context = new ExecutionContext(stack);
        Eq instance = new Eq();
        instance.execute(context);
        assertEquals(false, stack.peek());
    }

    @Test
    void emptyStackTest() throws Exception {
        Stack<Object> stack = new Stack<>();
        ExecutionContext context = new ExecutionContext(stack);
        Eq instance = new Eq();
        assertThrows(EmptyStackException.class, () -> instance.execute(context));
    }
}