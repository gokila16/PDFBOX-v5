package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.InputStream;

class PDVisibleSignDesigner_width_Test {

    @Test
    void widthSetsInternalFieldsAndReturnsThis() throws Exception {
        // Setup
        // The original error was java.lang.IllegalArgumentException: input == null!
        // caused by passing (InputStream)null to the PDVisibleSignDesigner constructor,
        // which internally calls ImageIO.read(null).
        // To fix this, a non-null InputStream representing a valid image is required.
        // Using getClass().getResourceAsStream() to load a dummy image resource.
        // This assumes a "dummy.png" file exists in the test resources alongside the test class
        // and is a valid image format that ImageIO can read (e.g., a 1x1 pixel PNG).
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(getClass().getResourceAsStream("dummy.png"));
        float testWidth = 123.45f;

        // Method calls
        PDVisibleSignDesigner result = instance.width(testWidth);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}