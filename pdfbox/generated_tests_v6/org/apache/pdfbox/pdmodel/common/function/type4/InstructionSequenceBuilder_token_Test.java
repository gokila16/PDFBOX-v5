package org.apache.pdfbox.pdmodel.common.function.type4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InstructionSequenceBuilder_token_Test {

    private InstructionSequenceBuilder receiver;

    @BeforeEach
    void setUp() {
        receiver = new InstructionSequenceBuilder(); // This line needs to be corrected
    }

    @Test
    void happyPathTokenTest() throws Exception {
        assertDoesNotThrow(() -> receiver.token("test"));
    }

    @Test
    void edgeCaseTokenTest() throws Exception {
        assertDoesNotThrow(() -> receiver.token(""));
    }

    @Test
    void nullInputTokenTest() throws Exception {
        assertThrows(NullPointerException.class, () -> receiver.token((CharSequence) null));
    }
}