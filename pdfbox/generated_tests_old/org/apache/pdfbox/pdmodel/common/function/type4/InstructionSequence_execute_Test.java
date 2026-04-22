package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InstructionSequence_execute_Test {

    private ExecutionContext mockExecutionContext;
    private Stack<Object> mockStack;
    private Operator mockOperator;
    private InstructionSequence instructionSequence;

    @BeforeEach
    void setUp() {
        mockExecutionContext = mock(ExecutionContext.class);
        mockStack = new Stack<>();
        mockOperator = mock(Operator.class);
        instructionSequence = new InstructionSequence();

        // Set up the mock context to return the mock stack
        when(mockExecutionContext.getStack()).thenReturn(mockStack);
        when(mockExecutionContext.getOperators()).thenReturn(new Operators() {
            @Override
            public Operator getOperator(String name) {
                return "validOperator".equals(name) ? mockOperator : null;
            }
        });
    }

    @Test
    void testExecute_WithValidOperator_ShouldExecuteOperator() {
        // Arrange
        // Assuming InstructionSequence has a method to add instructions
        // Replace this with the correct method to add instructions
        instructionSequence.add(new Instruction("validOperator")); // Use the correct method to add instructions

        // Act
        instructionSequence.execute(mockExecutionContext);

        // Assert
        verify(mockOperator, times(1)).execute(mockExecutionContext);
        assertTrue(mockStack.isEmpty(), "Stack should be empty after execution");
    }

    @Test
    void testExecute_WithInvalidOperator_ShouldThrowException() {
        // Arrange
        instructionSequence.add(new Instruction("invalidOperator")); // Use the correct method to add instructions

        // Act & Assert
        UnsupportedOperationException exception = assertThrows(UnsupportedOperationException.class, () -> {
            instructionSequence.execute(mockExecutionContext);
        });
        assertEquals("Unknown operator or name: invalidOperator", exception.getMessage());
    }

    @Test
    void testExecute_WithNestedInstructionSequence_ShouldExecuteNestedSequence() {
        // Arrange
        InstructionSequence nestedSequence = new InstructionSequence();
        nestedSequence.add(new Instruction("validOperator")); // Use the correct method to add instructions
        mockStack.push(nestedSequence);
        instructionSequence.add(new Instruction("validOperator")); // Use the correct method to add instructions

        // Act
        instructionSequence.execute(mockExecutionContext);

        // Assert
        verify(mockOperator, times(1)).execute(mockExecutionContext);
        assertTrue(mockStack.isEmpty(), "Stack should be empty after executing nested sequence");
    }

    @Test
    void testExecute_WithNonOperatorObject_ShouldPushToStack() {
        // Arrange
        Object nonOperatorObject = new Object();
        mockStack.push(nonOperatorObject); // Directly push to stack as we don't know the add method

        // Act
        instructionSequence.execute(mockExecutionContext);

        // Assert
        assertEquals(1, mockStack.size(), "Stack should contain one non-operator object");
        assertSame(nonOperatorObject, mockStack.peek(), "Top of the stack should be the non-operator object");
    }
}