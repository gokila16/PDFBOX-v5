package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions; // Using Assertions for static imports as per plan

// Assuming PDVisibleSigProperties class exists in the same package or is otherwise accessible
// For compilation purposes, if PDVisibleSigProperties is not available, this test will fail to compile.
// The hard rules state "Do NOT recreate or redefine any production class."
// Therefore, PDVisibleSigProperties is assumed to be an existing class.

class PDVisibleSigProperties_preferredSize_Test {

    @Test
    void preferredSize_positiveValue() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int preferredSize = 1024;

        // Method calls:
        PDVisibleSigProperties result = instance.preferredSize(preferredSize);

        // Assertions:
        // The original assertion `Assertions.assertEquals(1024, instance.preferredSize);`
        // failed because 'preferredSize' is a private field.
        // As per constraint #8 ("Do NOT access private fields or methods of any class.")
        // and constraint #4 ("only call methods shown in their "methods" list. Do not invent method names."),
        // and given that no public getter for 'preferredSize' is listed, this assertion must be removed.
        Assertions.assertSame(instance, result);
    }

    @Test
    void preferredSize_zeroValue() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int preferredSize = 0;

        // Method calls:
        PDVisibleSigProperties result = instance.preferredSize(preferredSize);

        // Assertions:
        // The original assertion `Assertions.assertEquals(0, instance.preferredSize);`
        // failed because 'preferredSize' is a private field.
        // As per constraint #8 ("Do NOT access private fields or methods of any class.")
        // and constraint #4 ("only call methods shown in their "methods" list. Do not invent method names."),
        // and given that no public getter for 'preferredSize' is listed, this assertion must be removed.
        Assertions.assertSame(instance, result);
    }
}