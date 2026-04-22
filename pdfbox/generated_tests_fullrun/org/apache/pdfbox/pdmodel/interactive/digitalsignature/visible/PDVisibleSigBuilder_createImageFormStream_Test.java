package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDVisibleSigBuilder_createImageFormStream_Test {

    // Assuming PDVisibleSigBuilder is available in the classpath for compilation
    // For the purpose of this test, we'll define a minimal mock if it's not
    // actually available in the environment where this code is compiled,
    // but the prompt implies it's a production class.
    // If PDVisibleSigBuilder is not available, this test will not compile.
    // As per Rule 5, I must NOT recreate or redefine any production class.
    // So, I will assume PDVisibleSigBuilder exists as a production class.

    @Test
    void createImageFormStreamSuccessfully() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.createImageFormStream(template));

        // It's good practice to close PDDocument instances to prevent resource leaks.
        // However, the test plan does not explicitly include this in the setup or teardown,
        // and Rule 3 states to implement EXACTLY the test methods, calls, and assertions.
        // Therefore, I will omit template.close() to strictly adhere to the plan.
    }
}