package org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class If_execute_Test {

    private ExecutionContext mockExecutionContext;
    private Stack<Object> mockStack;
    private InstructionSequence mockInstructionSequence;

    @BeforeEach
    void setUp() {
        mockExecutionContext = Mockito.mock(ExecutionContext.class);
        mockStack = Mockito.mock(Stack.class);
        mockInstructionSequence = Mockito.mock(InstructionSequence.class);
        
        when(mockExecutionContext.getStack()).thenReturn(mockStack);
    }

    @Test
    void testExecute_WhenConditionIsTrue_ShouldExecuteInstructionSequence() {
        // Arrange
        If conditionalOperator = new If(); // Assuming 'If' is the class containing the execute method
        when(mockStack.pop()).thenReturn(true, mockInstructionSequence); // First pop returns true, second returns the instruction sequence

        // Act
        conditionalOperator.execute(mockExecutionContext);

        // Assert
        verify(mockInstructionSequence, times(1)).execute(mockExecutionContext);
    }

    @Test
    void testExecute_WhenConditionIsFalse_ShouldNotExecuteInstructionSequence() {
        // Arrange
        If conditionalOperator = new If(); // Assuming 'If' is the class containing the execute method
        when(mockStack.pop()).thenReturn(false, mockInstructionSequence); // First pop returns false, second returns the instruction sequence

        // Act
        conditionalOperator.execute(mockExecutionContext);

        // Assert
        verify(mockInstructionSequence, never()).execute(mockExecutionContext);
    }
}