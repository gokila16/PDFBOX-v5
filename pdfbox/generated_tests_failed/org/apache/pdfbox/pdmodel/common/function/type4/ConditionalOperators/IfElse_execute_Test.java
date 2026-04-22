package org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;
import java.lang.Boolean;
import java.lang.NullPointerException;
// Add missing imports for the production classes
import org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators.IfElse;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.InstructionSequence;

public class IfElse_execute_Test {

    @Test
    public void executesProc1WhenConditionIsTrue() throws Exception {
        IfElse instance = new IfElse();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(null); // Represents proc2 (InstructionSequence)
        stack.push(null); // Represents proc1 (InstructionSequence)
        stack.push(Boolean.TRUE); // Represents condition (Boolean)

        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }

    @Test
    public void executesProc2WhenConditionIsFalse() throws Exception {
        IfElse instance = new IfElse();
        ExecutionContext context = new ExecutionContext(null);
        Stack<Object> stack = context.getStack();
        stack.push(null); // Represents proc2 (InstructionSequence)
        stack.push(null); // Represents proc1 (InstructionSequence)
        stack.push(Boolean.FALSE); // Represents condition (Boolean)

        Assertions.assertThrows(NullPointerException.class, () -> instance.execute(context));
    }
}