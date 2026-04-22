package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InstructionSequenceBuilder_parse_Test {

    @Test
    void testParse_ValidInput_ReturnsNonNullInstructionSequence() {
        // Given a valid Type 4 function text
        CharSequence functionText = "0 0 moveto 100 100 lineto stroke";

        // When parsing the function text
        InstructionSequence instructionSequence = InstructionSequenceBuilder.parse(functionText);

        // Then the instruction sequence should not be null
        assertNotNull(instructionSequence, "The instruction sequence should not be null.");
    }

    @Test
    void testParse_EmptyInput_ReturnsNonNullInstructionSequence() {
        // Given an empty Type 4 function text
        CharSequence functionText = "";

        // When parsing the function text
        InstructionSequence instructionSequence = InstructionSequenceBuilder.parse(functionText);

        // Then the instruction sequence should not be null
        assertNotNull(instructionSequence, "The instruction sequence should not be null.");
    }

    @Test
    void testParse_InvalidInput_ThrowsException() {
        // Given an invalid Type 4 function text
        CharSequence functionText = "invalid instruction";

        // When parsing the function text, then it should throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            InstructionSequenceBuilder.parse(functionText);
        }, "Parsing invalid input should throw an IllegalArgumentException.");
    }
}