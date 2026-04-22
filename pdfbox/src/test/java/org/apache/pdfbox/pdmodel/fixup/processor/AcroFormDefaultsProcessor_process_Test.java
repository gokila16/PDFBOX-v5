package org.apache.pdfbox.pdmodel.fixup.processor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

// The AcroFormDefaultsProcessor class is assumed to be available in the classpath
// and has a constructor that accepts a PDDocument instance.
// For compilation purposes, a dummy PDDocument class might be needed if not available.
// However, as per rule 5, we do not redefine production classes.
// We assume org.apache.pdfbox.pdmodel.PDDocument exists.
// For the purpose of this test, we only need to know that AcroFormDefaultsProcessor
// takes a PDDocument in its constructor and that calling process() on an instance
// initialized with a null PDDocument will lead to a NullPointerException.

class AcroFormDefaultsProcessor_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenDocumentIsNull() throws Exception {
        // Setup: AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(/* PDDocument */null);
        // As per rule 7, use the exact construction code.
        // The comment /* PDDocument */ indicates the type of the null argument.
        // Since the constructor is not overloaded, passing 'null' directly is appropriate.
        AcroFormDefaultsProcessor instance = new AcroFormDefaultsProcessor(null);

        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.process());
        Assertions.assertThrows(NullPointerException.class, () -> instance.process());
    }
}