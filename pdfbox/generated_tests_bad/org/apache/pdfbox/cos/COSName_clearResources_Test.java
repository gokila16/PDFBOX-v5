package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSName_clearResources_Test {

    @Test
    void clearResourcesSuccessfully() throws Exception {
        // Setup: none

        // Method calls and assertions
        Assertions.assertDoesNotThrow(() -> org.apache.pdfbox.cos.COSName.clearResources());
    }
}