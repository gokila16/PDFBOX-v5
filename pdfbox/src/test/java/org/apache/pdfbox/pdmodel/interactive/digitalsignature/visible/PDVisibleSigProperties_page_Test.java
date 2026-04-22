package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PDVisibleSigProperties_page_Test {

    @Test
    void setsPageNumberToZeroAndReturnsThis() throws Exception {
        // Setup
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        int page = 0;

        // Method calls
        PDVisibleSigProperties result = instance.page(page);

        // Assertions
        // Assumes 'page' field is accessible for assertion in the test context.
        // In a real scenario, if 'page' were private, a getter method would be used.
        // For the purpose of this test plan, direct field access is specified.
        assertEquals(0, instance.page);
        assertSame(instance, result);
    }
}