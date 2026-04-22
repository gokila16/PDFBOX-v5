package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.CharSequence;

public class InstructionSequenceBuilder_parse_Test {

    @Test
    void parseValidInputReturnsInstructionSequence() throws Exception {
        // Setup: CharSequence text = "test";
        CharSequence text = "test";

        // Method calls: InstructionSequence result = InstructionSequenceBuilder.parse(text);
        InstructionSequence result = InstructionSequenceBuilder.parse(text);

        // Assertions: assertNotNull(result, "InstructionSequence should not be null for valid input 'test'");
        Assertions.assertNotNull(result, "InstructionSequence should not be null for valid input 'test'");
    }
}