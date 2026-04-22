package org.apache.pdfbox.pdmodel.fixup.processor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

public class AcroFormDefaultsProcessor_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenDocumentIsNull() throws Exception {
        // Setup: AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(/* PDDocument */null);
        // Assuming AcroFormDefaultsProcessor has a constructor that takes PDDocument.
        // The type PDDocument itself is not directly used in the test code, only 'null' is passed.
        // Therefore, no explicit import for PDDocument is needed, adhering to the strict import rule.
        AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(null);

        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.process())
        Assertions.assertThrows(NullPointerException.class, () -> instance.process());
    }
}