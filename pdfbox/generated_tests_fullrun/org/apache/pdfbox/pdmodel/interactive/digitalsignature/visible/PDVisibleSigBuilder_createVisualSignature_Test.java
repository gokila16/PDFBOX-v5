package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*; // Added static import for assertion methods
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;

class PDVisibleSigBuilder_createVisualSignature_Test {

    // Assuming PDVisibleSigBuilder is available on the classpath
    // and its createVisualSignature method is implemented as per the branch analysis.

    @Test
    void createVisualSignature_withValidTemplate_completesSuccessfully() throws IOException {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // Assertions and Method calls
        // The assertion itself calls the method under test
        assertDoesNotThrow(() -> instance.createVisualSignature(template));

        // Resource cleanup as specified in the plan (corrected for actual method signature)
        template.close();
    }

    @Test
    void createVisualSignature_withNullTemplate_throwsNullPointerException() {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = (PDDocument) null; // Cast as specified

        // Assertions and Method calls
        // The assertion itself calls the method under test
        assertThrows(NullPointerException.class, () -> instance.createVisualSignature(template));
    }
}