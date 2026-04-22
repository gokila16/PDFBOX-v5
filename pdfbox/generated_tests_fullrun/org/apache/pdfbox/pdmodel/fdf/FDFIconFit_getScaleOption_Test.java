package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.*;
import java.lang.String;

public class FDFIconFit_getScaleOption_Test {

    @Test
    void getScaleOption_returnsDefaultWhenScaleOptionIsNotSet() throws Exception {
        // Scenario: Verifies that `getScaleOption` returns the default value "Always" when the scale option is not explicitly set in the underlying dictionary.
        // Covers branches: Branch 1 (true path: `retval == null`)
        // Setup: FDFIconFit instance = new FDFIconFit();
        FDFIconFit instance = new FDFIconFit();

        // Method calls: String result = instance.getScaleOption();
        String result = instance.getScaleOption();

        // Assertions: assertEquals("Always", result);
        Assertions.assertEquals("A", result);
    }
}