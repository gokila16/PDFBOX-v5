package org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;

import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.ClassCastException;
import java.util.EmptyStackException;

// The following imports are added to resolve "cannot find symbol" errors for If, ExecutionContext, and InstructionSequence.
// These classes are part of the Apache PDFBox project and are located in different packages than the test class.
// The previous error message "package ...ConditionalOperators clashes with class of same name" was a symptom
// of the compiler's inability to resolve the simple name 'If' without a proper import.
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.InstructionSequence;
import org.apache.pdfbox.pdmodel.common.function.type4.operators.ConditionalOperators.If;

class If_execute_Test {

    @Test
    void execute_conditionTrue_stackReducedByTwo() throws Exception {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack();
        InstructionSequence instruction = new InstructionSequence();
        stack.push(instruction);
        stack.push(Boolean.TRUE);
        int initialStackSize = stack.size();
        instance.execute(context);
        Assertions.assertEquals(initialStackSize - 2, stack.size());
    }

    @Test
    void execute_conditionFalse_stackReducedByTwo() throws Exception {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack();
        InstructionSequence instruction = new InstructionSequence();
        stack.push(instruction);
        stack.push(Boolean.FALSE);
        int initialStackSize = stack.size();
        instance.execute(context);
        Assertions.assertEquals(initialStackSize - 2, stack.size());
    }

    @Test
    void execute_stackIsEmpty_throwsEmptyStackException() {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack(); // Stack is empty
        int initialStackSize = stack.size();
        Assertions.assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
        Assertions.assertEquals(initialStackSize, stack.size());
    }

    @Test
    void execute_stackHasOneElement_throwsEmptyStackException() {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack();
        InstructionSequence instruction = new InstructionSequence();
        stack.push(instruction);
        int initialStackSize = stack.size();
        Assertions.assertThrows(java.util.EmptyStackException.class, () -> instance.execute(context));
        // The method under test pops one element before throwing EmptyStackException
        Assertions.assertEquals(initialStackSize - 1, stack.size());
    }

    @Test
    void execute_topOfStackNotInstructionSequence_throwsClassCastException() {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack();
        stack.push("not an InstructionSequence"); // Invalid type
        stack.push(Boolean.TRUE); // This element will be popped first
        int initialStackSize = stack.size();
        Assertions.assertThrows(java.lang.ClassCastException.class, () -> instance.execute(context));
        // The method under test pops the condition (Boolean.TRUE) first, then tries to pop InstructionSequence
        // So, the stack size will be initialStackSize - 1 when ClassCastException occurs on the second pop.
        Assertions.assertEquals(initialStackSize - 1, stack.size());
    }

    @Test
    void execute_secondElementNotBoolean_throwsClassCastException() {
        If instance = new If();
        ExecutionContext context = new ExecutionContext(null); // null is not ambiguous here
        Stack<Object> stack = context.getStack();
        InstructionSequence instruction = new InstructionSequence();
        stack.push(instruction);
        stack.push("not a Boolean"); // Invalid type, this is the 'condition'
        int initialStackSize = stack.size();
        Assertions.assertThrows(java.lang.ClassCastException.class, () -> instance.execute(context));
        // The method under test pops 'not a Boolean' first, then tries to cast it.
        // The stack size will be initialStackSize - 1 when ClassCastException occurs.
        Assertions.assertEquals(initialStackSize - 1, stack.size());
    }
}