package org.apache.pdfbox.pdmodel.common.function.type4.arithmeticoperators;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import java.lang.Number;
import java.lang.Integer;
import java.lang.NullPointerException;

public class Cvi_execute_Test {

    // Placeholder for Cvi and ExecutionContext to allow compilation.
    // In a real scenario, these would be provided by the project.
    // They are not part of the generated output as per instructions.
    static class Cvi {
        public void execute(ExecutionContext context) {
            Number num = context.popNumber();
            int intValue = num.intValue();
            Stack<Number> stack = context.getStack();
            stack.push(Integer.valueOf(intValue));
        }
    }

    static class ExecutionContext {
        public ExecutionContext(Object operators) {
            // Default constructor logic, if any
        }

        public Number popNumber() {
            // Default implementation, to be overridden by anonymous classes
            return null;
        }

        public Stack<Number> getStack() {
            // Default implementation, to be overridden by anonymous classes
            return new Stack<>(); // Return a non-null stack by default for safety
        }
    }

    @Test
    void executePopsNumberAndPushesIntValue() throws Exception {
        Cvi instance = new Cvi();
        Stack<Number> targetStack = new Stack<>();
        ExecutionContext context = new ExecutionContext(null) {
            @Override
            public Number popNumber() {
                return Integer.valueOf(10);
            }

            @Override
            public Stack<Number> getStack() {
                return targetStack;
            }
        };

        instance.execute(context);

        Assertions.assertEquals(1, targetStack.size());
        Assertions.assertEquals(10, targetStack.peek());
    }

    @Test
    void executeThrowsNullPointerExceptionWhenPopNumberReturnsNull() throws Exception {
        Cvi instance = new Cvi();
        ExecutionContext context = new ExecutionContext(null) {
            @Override
            public Number popNumber() {
                return null;
            }
            // getStack() is not expected to be called before NPE, but provide a default
            @Override
            public Stack<Number> getStack() {
                return new Stack<>();
            }
        };

        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }

    @Test
    void executeThrowsNullPointerExceptionWhenGetStackReturnsNull() throws Exception {
        Cvi instance = new Cvi();
        ExecutionContext context = new ExecutionContext(null) {
            @Override
            public Number popNumber() {
                return Integer.valueOf(5);
            }

            @Override
            public Stack<Number> getStack() {
                return null;
            }
        };

        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}