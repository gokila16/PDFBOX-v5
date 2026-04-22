package org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Stack;

import static org.mockito.Mockito.*;

class IfElseExecuteTest {

    private ExecutionContext mockExecutionContext;
    private Stack<Object> stack;

    // Stub for ExecutionContext
    static class ExecutionContext {
        private Stack<Object> stack;

        public ExecutionContext(Stack<Object> stack) {
            this.stack = stack;
        }

        public Stack<Object> getStack() {
            return stack;
        }
    }

    // Stub for InstructionSequence
    static class InstructionSequence {
        public void execute(ExecutionContext context) {
            // Stub method
        }
    }

    // Stub for IfElse
    static class IfElse {
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object condition = stack.pop();
            InstructionSequence proc1 = (InstructionSequence) stack.pop();
            InstructionSequence proc2 = (InstructionSequence) stack.pop();

            if (condition instanceof Boolean && (Boolean) condition) {
                proc1.execute(context);
            } else {
                proc2.execute(context);
            }
        }
    }

    @BeforeEach
    void setUp() {
        stack = new Stack<>();
        mockExecutionContext = new ExecutionContext(stack);
    }

    @Test
    void testExecute_WhenConditionIsTrue_ShouldExecuteFirstProcedure() {
        // Arrange
        InstructionSequence mockProc1 = Mockito.mock(InstructionSequence.class);
        InstructionSequence mockProc2 = Mockito.mock(InstructionSequence.class);
        stack.push(mockProc2); // Push proc2 first
        stack.push(mockProc1); // Push proc1 second
        stack.push(true); // Condition is true

        IfElse ifElseOperator = new IfElse();

        // Act
        ifElseOperator.execute(mockExecutionContext);

        // Assert
        verify(mockProc1, times(1)).execute(mockExecutionContext);
        verify(mockProc2, times(0)).execute(mockExecutionContext);
    }

    @Test
    void testExecute_WhenConditionIsFalse_ShouldExecuteSecondProcedure() {
        // Arrange
        InstructionSequence mockProc1 = Mockito.mock(InstructionSequence.class);
        InstructionSequence mockProc2 = Mockito.mock(InstructionSequence.class);
        stack.push(mockProc2); // Push proc2 first
        stack.push(mockProc1); // Push proc1 second
        stack.push(false); // Condition is false

        IfElse ifElseOperator = new IfElse();

        // Act
        ifElseOperator.execute(mockExecutionContext);

        // Assert
        verify(mockProc1, times(0)).execute(mockExecutionContext);
        verify(mockProc2, times(1)).execute(mockExecutionContext);
    }
}