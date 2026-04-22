package org.apache.pdfbox.pdmodel.common.function.type4;

import java.util.List;
import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class InstructionSequence_execute_Test {

    @Test
    void executeWithValidInstructions() throws Exception {
        InstructionSequence instance = new InstructionSequence();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push("validOperator");
        instance.execute(context);
        Assertions.assertTrue(context.getStack().isEmpty(), "Stack should be empty after execution");
    }

    @Test
    void executeWithUnknownOperator() throws Exception {
        InstructionSequence instance = new InstructionSequence();
        ExecutionContext context = new ExecutionContext((Operators) null);
        context.getStack().push("unknownOperator");
        Assertions.assertThrows(UnsupportedOperationException.class, () -> instance.execute(context));
    }

    @Test
    void executeWithNestedInstructionSequence() throws Exception {
        InstructionSequence instance = new InstructionSequence();
        ExecutionContext context = new ExecutionContext((Operators) null);
        InstructionSequence nestedSequence = new InstructionSequence();
        context.getStack().push(nestedSequence);
        instance.execute(context);
        Assertions.assertTrue(context.getStack().isEmpty(), "Stack should be empty after executing nested sequences");
    }
}